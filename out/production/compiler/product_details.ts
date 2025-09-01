import { Component, Inject, PLATFORM_ID } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
// @ts-ignore
import { FormsModule } from '@angular/forms';
// @ts-ignore
import { RouterModule } from '@angular/router';
// @ts-ignore
import { ProductService, Product } from '../services/product.service';
import { Observable } from 'rxjs';

@Component({
    selector: 'app-product-details',
    standalone: true,
    imports: [CommonModule, FormsModule, RouterModule],
    styleUrls: ['./product-details.component.css'],
    template: `
    <div class="controls">
      <button (click)="toggleAddForm()" class="btn">
        {{ showAddForm ? 'Hide' : 'Show' }} Add Form
      </button>
      <button (click)="clearAll()" class="btn">Clear saved products</button>
      <span style="color:#777; font-size:13px;">Products: {{ (products$ | async)?.length || 0 }}</span>
      <span *ngIf="!isBrowser" style="margin-left:8px; color:#b85;">(server render — storage disabled)</span>
    </div>

    <div *ngIf="showAddForm" class="add-form">
      <form (ngSubmit)="addOrUpdateProduct()" novalidate style="width:100%;">
        <input name="name" [(ngModel)]="newProduct.name" placeholder="Name (required)" required
               style="padding:8px; border:1px solid #ccc; border-radius:6px; min-width:200px;" />

        <div style="display:flex; align-items:center; gap:8px;">
          <input #fileInput type="file" accept="image/*" (change)="onFileSelected($event)" style="display:none" />
          <button type="button" (click)="fileInput.click()" class="btn">Choose Image...</button>
          <button type="button" (click)="clearSelectedFile()" class="btn">Clear File</button>
        </div>

        <div *ngIf="selectedFileDataUrl" style="display:flex; align-items:center; gap:8px;">
          <img [src]="selectedFileDataUrl" alt="preview" class="preview-small" />
          <small class="muted">Selected file preview</small>
        </div>



        <div style="display:flex; gap:8px; align-items:center; margin-top:8px;">
          <button type="submit" class="btn btn-primary">
            {{ editingIndex === null ? 'Add Product' : 'Update Product' }}
          </button>
   
        </div>
      </form>

      <div *ngIf="fileError" style="color:crimson; margin-top:8px;">{{ fileError }}</div>
      <div style="margin-top:8px; color:#666; font-size:13px;">
        <span class="muted">Tip:</span> Choose an image from your device (it will open the file browser). If no image is chosen, a default icon will be displayed.
      </div>
    </div>

    <div class="wrapper">
      <div class="details">
        <ng-container *ngIf="selectedProduct; else noProduct">
          <h2>{{ selectedProduct?.name }}</h2>

          <div class="main-image">
            <ng-container *ngIf="hasImage(selectedProduct); else svgIconLarge">
              <img [src]="selectedProduct!.image" alt="Product Image" class="main-image" />
            </ng-container>
            <ng-template #svgIconLarge>
              <div style="width:300px; height:200px; display:flex; align-items:center; justify-content:center; border:1px dashed #ddd; border-radius:6px;">
                <svg width="80" height="80" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg" aria-hidden="true">
                  <rect x="3" y="3" width="18" height="18" rx="2" stroke="#999" stroke-width="1.5" fill="none"/>
                  <path d="M7 14l3-3 2 2 3-4 3 5" stroke="#999" stroke-width="1.5" fill="none" stroke-linecap="round" stroke-linejoin="round"/>
                </svg>
              </div>
            </ng-template>
          </div>

          <p>{{ selectedProduct?.details }}</p>
        </ng-container>
        <ng-template #noProduct>
          <h2 style="padding:20px 0;">Select a product</h2>
        </ng-template>
      </div>

      <div class="list">
        <ng-container *ngFor="let product of (products$ | async); let i = index">
          <!-- anchor opens tab جديد، اضفت rel للأمان -->
          <a class="product-card"
             [routerLink]="['/product', i]"
             target="_blank"
             rel="noopener noreferrer"
             style="text-decoration:none; color:inherit; display:flex; align-items:center; padding:8px; gap:12px;"
             (click)="selectProduct(product)">
            <div class="thumb">
              <ng-container *ngIf="hasImage(product); else svgIconSmall">
                <img [src]="product.image" alt="thumb" style="width:50px; height:50px; object-fit:cover; border-radius:4px;" />
              </ng-container>
              <ng-template #svgIconSmall>
                <svg width="36" height="36" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg" aria-hidden="true">
                  <rect x="3" y="3" width="18" height="18" rx="2" stroke="#999" stroke-width="1.2" fill="none"/>
                  <path d="M7 14l3-3 2 2 3-4 3 5" stroke="#999" stroke-width="1.2" fill="none" stroke-linecap="round" stroke-linejoin="round"/>
                </svg>
              </ng-template>
            </div>

            <div style="flex:1; min-width:0;">
              <h3 style="margin:0; white-space:nowrap; overflow:hidden; text-overflow:ellipsis;">{{ product.name }}</h3>
              <small class="muted" style="display:block; white-space:nowrap; overflow:hidden; text-overflow:ellipsis;">{{ product.details }}</small>
            </div>

            <!-- أزرار التحرير/الحذف: أمنع التنقّل عندما يُضغط عليها -->
            <div class="right-actions" style="margin-left:12px; display:flex; gap:6px;">
              <button type="button"
                      (click)="editProduct(i); $event.stopPropagation(); $event.preventDefault()"
                      title="Edit" class="btn">✎</button>

              <button type="button"
                      (click)="deleteProduct(i); $event.stopPropagation(); $event.preventDefault()"
                      title="Delete" class="btn">✕</button>
            </div>
          </a>
        </ng-container>
      </div>
    </div>
  `
})
export class ProductDetailsComponent {
    isBrowser = false;
    showAddForm = true;
    selectedProduct: Product | null = null;
    products$: Observable<Product[]>;
    newProduct: Product = { name: '', image: '', details: '' };

    selectedFileDataUrl: string | null = null;
    fileError = '';

    // index of product being edited; null when adding new product
    editingIndex: number | null = null;

    constructor(
        private productService: ProductService,
        @Inject(PLATFORM_ID) private platformId: Object
    ) {
        this.isBrowser = isPlatformBrowser(this.platformId);
        this.products$ = this.productService.products$;
    }

    toggleAddForm() {
        this.showAddForm = !this.showAddForm;
    }

    selectProduct(p: Product) {
        this.selectedProduct = p;
    }

    hasImage(p: Product | null): boolean {
        if (!p) return false;
        const img = (p.image || '').trim();
        return img.length > 0;
    }

    onFileSelected(event: Event) {
        if (!this.isBrowser) {
            this.fileError = 'File selection is only available in browser.';
            return;
        }

        this.fileError = '';
        const input = event.target as HTMLInputElement;
        if (!input.files || input.files.length === 0) {
            this.selectedFileDataUrl = null;
            return;
        }

        const file = input.files[0];
        const maxBytes = 5 * 1024 * 1024;
        if (file.size > maxBytes) {
            this.fileError = 'File too large — please choose an image smaller than 5 MB.';
            input.value = '';
            this.selectedFileDataUrl = null;
            return;
        }

        const reader = new FileReader();
        reader.onload = () => {
            const result = reader.result as string;
            this.selectedFileDataUrl = result;
            this.newProduct.image = result; // image from file
            console.log('file selected, data URL length:', result.length);
        };
        reader.onerror = () => {
            this.fileError = 'Failed to read file.';
            this.selectedFileDataUrl = null;
        };

        reader.readAsDataURL(file);
    }

    clearSelectedFile() {
        this.selectedFileDataUrl = null;
        this.newProduct.image = '';
        this.fileError = '';
    }

    addOrUpdateProduct() {
        const name = this.newProduct.name?.trim();
        if (!name) {
            console.warn('product name required');
            return;
        }

        const image = (this.newProduct.image && this.newProduct.image.trim()) ? this.newProduct.image.trim() : '';
        const details = this.newProduct.details?.trim() || 'No details provided';
        const p: Product = { name, image, details };

        if (this.editingIndex === null) {
            this.productService.addProduct(p);
        } else {
            this.productService.updateProduct(this.editingIndex, p);
        }

        // after add/update show it and reset form
        this.selectedProduct = p;
        this.resetForm();
    }

    editProduct(index: number) {
        const prod = this.productService.getSnapshot()[index];
        if (!prod) return;
        this.newProduct = { ...prod };
        this.selectedFileDataUrl = prod.image && prod.image.trim() ? prod.image : null;
        this.editingIndex = index;
        this.showAddForm = true;
    }

    resetForm() {
        this.newProduct = { name: '', image: '', details: '' };
        this.selectedFileDataUrl = null;
        this.fileError = '';
        this.editingIndex = null;
    }

    deleteProduct(index: number) {
        // cancel edit if deleting the item currently being edited
        if (this.editingIndex !== null && this.editingIndex === index) {
            this.resetForm();
        }

        // clear selection if deleting selected product
        const snapshot = this.productService.getSnapshot();
        if (this.selectedProduct && snapshot[index] === this.selectedProduct) {
            this.selectedProduct = null;
        }

        this.productService.deleteProduct(index);
    }

    clearAll() {
        this.productService.clearAll();
        this.selectedProduct = null;
        this.resetForm();
    }
}




// import { Component } from '@angular/core';
// import { CommonModule } from '@angular/common';
// // @ts-ignore
// import { FormsModule } from '@angular/forms';
//
// interface Product {
//     name: string;
//     image: string; // data URL or '' if not available
//     details: string;
// }
//
// const STORAGE_KEY = 'product_display_products_v1';
//
// @Component({
//     selector: 'app-product-details',
//     standalone: true,
//     imports: [CommonModule, FormsModule],
//     template: `
//         <div style="padding:12px; display:flex; gap:8px; align-items:center;">
//             <button (click)="toggleAddForm()" style="padding:8px 10px; cursor:pointer;">
//                 {{ showAddForm ? 'Hide' : 'Show' }} Add Form
//             </button>
//             <button (click)="clearStorage()" style="padding:8px 10px; cursor:pointer;">Clear saved products</button>
//             <span style="color:#777; font-size:13px;">Products: {{ products.length }}</span>
//             <span *ngIf="!isBrowser" style="margin-left:8px; color:#b85;">(server render — storage disabled)</span>
//         </div>
//
//         <div *ngIf="showAddForm" style="padding:12px; border:1px dashed #cfc; margin:12px; border-radius:8px; background:#fafafa;">
//             <form (ngSubmit)="addProduct()" style="display:flex; gap:8px; flex-wrap:wrap; align-items:center;">
//                 <input name="name" [(ngModel)]="newProduct.name" placeholder="Name (required)" required
//                        style="padding:8px; border:1px solid #ccc; border-radius:6px; min-width:200px;" />
//
//                 <div style="display:flex; align-items:center; gap:8px;">
//                     <input
//                             #fileInput
//                             type="file"
//                             accept="image/*"
//                             (change)="onFileSelected($event)"
//                             style="display:none"
//                     />
//                     <button type="button" (click)="fileInput.click()" style="padding:8px 12px; cursor:pointer;">
//                         Choose Image...
//                     </button>
//                     <button type="button" (click)="clearSelectedFile()" style="padding:8px 12px; cursor:pointer;">
//                         Clear File
//                     </button>
//                 </div>
//
//                 <div *ngIf="selectedFileDataUrl" style="display:flex; align-items:center; gap:8px;">
//                     <img [src]="selectedFileDataUrl" alt="preview" style="width:60px; height:60px; object-fit:cover; border-radius:6px; border:1px solid #ddd;" />
//                     <small style="color:#555;">Selected file preview</small>
//                 </div>
//
//                 <input name="details" [(ngModel)]="newProduct.details" placeholder="Short details (optional)"
//                        style="padding:8px; border:1px solid #ccc; border-radius:6px; min-width:200px;" />
//
//                 <div style="display:flex; gap:8px; align-items:center;">
//                     <button type="submit" style="padding:8px 12px; border-radius:6px; cursor:pointer;">Add Product</button>
//                     <button type="button" (click)="resetForm()" style="padding:8px 12px; border-radius:6px; cursor:pointer;">Reset</button>
//                 </div>
//             </form>
//
//             <div *ngIf="fileError" style="color:crimson; margin-top:8px;">{{ fileError }}</div>
//             <div style="margin-top:8px; color:#666; font-size:13px;">
//                 Tip: Choose an image from your device (it will open the file browser). If no image is chosen, a default icon will be displayed.
//             </div>
//         </div>
//
//         <div style="display:flex; gap:0;">
//             <div style="flex:1; padding:20px; border-right:1px solid #ddd;">
//                 <ng-container *ngIf="selectedProduct; else noProduct">
//                     <h2>{{ selectedProduct.name }}</h2>
//
//                     <!-- Main image area: show image if exists otherwise icon -->
//                     <div style="width:300px; height:auto; margin-bottom:16px;">
//                         <ng-container *ngIf="hasImage(selectedProduct); else svgIconLarge">
//                             <img [src]="selectedProduct.image" alt="Product Image"
//                                  style="width:300px; height:auto; display:block; object-fit:cover;" />
//                         </ng-container>
//                         <ng-template #svgIconLarge>
//                             <!-- simple SVG icon (large) -->
//                             <div style="width:300px; height:200px; display:flex; align-items:center; justify-content:center; border:1px dashed #ddd; border-radius:6px;">
//                                 <svg width="80" height="80" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg" aria-hidden="true">
//                                     <rect x="3" y="3" width="18" height="18" rx="2" stroke="#999" stroke-width="1.5" fill="none"/>
//                                     <path d="M7 14l3-3 2 2 3-4 3 5" stroke="#999" stroke-width="1.5" fill="none" stroke-linecap="round" stroke-linejoin="round"/>
//                                 </svg>
//                             </div>
//                         </ng-template>
//                     </div>
//
//                     <p>{{ selectedProduct.details }}</p>
//                 </ng-container>
//                 <ng-template #noProduct>
//                     <h2 style="padding:20px 0;">Select a product</h2>
//                 </ng-template>
//             </div>
//
//             <div style="flex:1; padding:20px;">
//                 <div *ngFor="let product of products; let i = index"
//                      (click)="selectProduct(product)"
//                      style="cursor:pointer; border:1px solid #ddd; border-radius:8px; margin-bottom:10px; padding:10px; display:flex; align-items:center;">
//
//                     <!-- thumbnail: image or small icon -->
//                     <div style="width:50px; height:50px; margin-right:10px; display:flex; align-items:center; justify-content:center;">
//                         <ng-container *ngIf="hasImage(product); else svgIconSmall">
//                             <img [src]="product.image" alt="thumb" style="width:50px; height:50px; object-fit:cover; border-radius:4px;" />
//                         </ng-container>
//                         <ng-template #svgIconSmall>
//                             <svg width="36" height="36" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg" aria-hidden="true">
//                                 <rect x="3" y="3" width="18" height="18" rx="2" stroke="#999" stroke-width="1.2" fill="none"/>
//                                 <path d="M7 14l3-3 2 2 3-4 3 5" stroke="#999" stroke-width="1.2" fill="none" stroke-linecap="round" stroke-linejoin="round"/>
//                             </svg>
//                         </ng-template>
//                     </div>
//
//                     <div style="flex:1;">
//                         <h3 style="margin:0;">{{ product.name }}</h3>
//                         <small style="color:#666;">{{ product.details }}</small>
//                     </div>
//                     <button (click)="deleteProduct(i); $event.stopPropagation()" title="Delete" style="margin-left:8px; padding:6px 8px; cursor:pointer;">
//                         ✕
//                     </button>
//                 </div>
//             </div>
//         </div>
//     `
// })
// export class ProductDetailsComponent {
//     // compatible with your grammar (no @Inject / PLATFORM_ID / optional chaining in template)
//     isBrowser = typeof window !== 'undefined' && typeof document !== 'undefined';
//
//     showAddForm = true;
//     selectedProduct: Product | null = null;
//     products: Product[] = [];
//     newProduct: Product = { name: '', image: '', details: '' };
//
//     selectedFileDataUrl: string | null = null;
//     fileError = '';
//
//     constructor() {
//         this.loadProductsFromStorage();
//         console.log('ProductDetailsComponent constructed, isBrowser=', this.isBrowser, 'products=', this.products.length);
//     }
//
//     toggleAddForm() {
//         this.showAddForm = !this.showAddForm;
//     }
//
//     selectProduct(p: Product) {
//         this.selectedProduct = p;
//     }
//
//     hasImage(p: Product | null): boolean {
//         if (!p) return false;
//         const img = (p.image || '').trim();
//         return img.length > 0;
//     }
//
//     onFileSelected(event: Event) {
//         if (!this.isBrowser) {
//             this.fileError = 'File selection is only available in browser.';
//             return;
//         }
//
//         this.fileError = '';
//         const input = event.target as HTMLInputElement;
//         if (!input.files || input.files.length === 0) {
//             this.selectedFileDataUrl = null;
//             return;
//         }
//
//         const file = input.files[0];
//         const maxBytes = 5 * 1024 * 1024;
//         if (file.size > maxBytes) {
//             this.fileError = 'File too large — please choose an image smaller than 5 MB.';
//             input.value = '';
//             this.selectedFileDataUrl = null;
//             return;
//         }
//
//         const reader = new FileReader();
//         reader.onload = () => {
//             const result = reader.result as string;
//             this.selectedFileDataUrl = result;
//             this.newProduct.image = result; // image from file
//             console.log('file selected, data URL length:', result.length);
//         };
//         reader.onerror = () => {
//             this.fileError = 'Failed to read file.';
//             this.selectedFileDataUrl = null;
//         };
//
//         reader.readAsDataURL(file);
//     }
//
//     clearSelectedFile() {
//         this.selectedFileDataUrl = null;
//         this.newProduct.image = '';
//         this.fileError = '';
//     }
//
//     addProduct() {
//         const name = (this.newProduct.name || '').trim();
//         if (!name) {
//             console.warn('product name required');
//             return;
//         }
//
//         const image = (this.newProduct.image || '').trim();
//         const details = (this.newProduct.details || '').trim() || 'No details provided';
//
//         const p: Product = { name, image, details };
//         this.products.unshift(p);
//
//         this.selectedProduct = p;
//
//         this.saveProductsToStorage();
//         console.log('added product', p);
//         this.resetForm();
//     }
//
//     resetForm() {
//         this.newProduct = { name: '', image: '', details: '' };
//         this.selectedFileDataUrl = null;
//         this.fileError = '';
//     }
//
//     deleteProduct(index: number) {
//         this.products.splice(index, 1);
//         this.saveProductsToStorage();
//         if (this.selectedProduct && this.products.indexOf(this.selectedProduct) === -1) {
//             this.selectedProduct = null;
//         }
//     }
//
//     saveProductsToStorage() {
//         if (!this.isBrowser) {
//             console.warn('saveProductsToStorage skipped (not browser)');
//             return;
//         }
//         try {
//             localStorage.setItem(STORAGE_KEY, JSON.stringify(this.products));
//             console.log('products saved to localStorage:', this.products.length);
//         } catch (err) {
//             console.error('Failed to save products to localStorage', err);
//         }
//     }
//
//     loadProductsFromStorage() {
//         if (this.isBrowser) {
//             try {
//                 const raw = localStorage.getItem(STORAGE_KEY);
//                 if (raw) {
//                     const parsed = JSON.parse(raw) as Product[];
//                     if (Array.isArray(parsed)) {
//                         this.products = parsed;
//                         return;
//                     }
//                 }
//             } catch (err) {
//                 console.error('Failed to load products from localStorage', err);
//             }
//         }
//         this.products = [];
//     }
//
//     clearStorage() {
//         if (this.isBrowser) {
//             localStorage.removeItem(STORAGE_KEY);
//             this.products = [];
//             this.selectedProduct = null;
//             console.log('localStorage cleared, product list is now empty');
//         } else {
//             console.warn('clearStorage skipped (not browser)');
//         }
//     }
// }
