import { Component } from '@angular/core';

@Component({
  selector: 'app-product-details-nodes',
  standalone: true,
  template: `\n    <style>\n      .nodes-dump{white-space:pre; font-family:ui-monospace,Consolas,monospace; font-size:12px; line-height:1.4;}\n      .nodes-title{margin:8px 0; font-weight:600;}\n    </style>\n    <div class=\"nodes-title\">HTML Nodes</div>\n    <pre class=\"nodes-dump\" [innerText]=\"htmlDump\"></pre>\n    <div class=\"nodes-title\">CSS Nodes</div>\n    <pre class=\"nodes-dump\" [innerText]=\"cssDump\"></pre>\n  `
})
export class ProductDetailsNodes {
  htmlDump = `HtmlDocument{

HtmlElement{
  tagName='<template>', htmlContents=
    HtmlContent{ text='\`
    <div class="controls">
      <button (click)="toggleAddForm()" class="btn">
        {{ showAddForm ? \'Hide\' : \'Show\' }} Add Form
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
            {{ editingIndex === null ? \'Add Product\' : \'Update Product\' }}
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
             [routerLink]="[\'/product\', i]"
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
  \`' }
}

}
`;
  cssDump  = `[
CssContent{

/* inline #1 */
color:#777; font-size:13px;

/* inline #2 */
margin-left:8px; color:#b85;

/* inline #3 */
width:100%;

/* inline #4 */
padding:8px; border:1px solid #ccc; border-radius:6px; min-width:200px;

/* inline #5 */
display:flex; align-items:center; gap:8px;

/* inline #6 */
display:none

/* inline #7 */
display:flex; align-items:center; gap:8px;

/* inline #8 */
display:flex; gap:8px; align-items:center; margin-top:8px;

/* inline #9 */
color:crimson; margin-top:8px;

/* inline #10 */
margin-top:8px; color:#666; font-size:13px;

/* inline #11 */
width:300px; height:200px; display:flex; align-items:center; justify-content:center; border:1px dashed #ddd; border-radius:6px;

/* inline #12 */
padding:20px 0;

/* inline #13 */
text-decoration:none; color:inherit; display:flex; align-items:center; padding:8px; gap:12px;

/* inline #14 */
width:50px; height:50px; object-fit:cover; border-radius:4px;

/* inline #15 */
flex:1; min-width:0;

/* inline #16 */
margin:0; white-space:nowrap; overflow:hidden; text-overflow:ellipsis;

/* inline #17 */
display:block; white-space:nowrap; overflow:hidden; text-overflow:ellipsis;

/* inline #18 */
margin-left:12px; display:flex; gap:6px;

}
]
/* ============================= */`;
}

