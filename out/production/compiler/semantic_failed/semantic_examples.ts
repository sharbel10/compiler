// semantic_examples.ts
// حالات سيمانتيك لإظهار التحقق الدلالي تبعنا

// 1) Invalid method call (undeclared function)
export class Test1 {
    run(): void {
        unknown(); // ❌ استدعاء دالة غير معرّفة
    }
}

// 2) Double variable declaration (properties بنفس الاسم)
export class Test2 {
    x = 5;
    x = 10; // ❌ إعادة تعريف نفس الخاصية
}

// 3) Undeclared variable in interpolation (ضمن template)
@Component({
    selector: 'ex-interp',
    standalone: true,
    template: `
    <h2>{{ selectedProduct.name }}</h2>  <!-- ❌ selectedProduct غير معرّف بالكلاس -->
  `
})
export class ExInterp {}

// 4) Missing return type in method declaration
export class Test4 {
    myFunc() { // ❌ ما حدد return type
        let x = 5;
    }
}

// 5) Duplicate method declaration
export class Test5 {
    myFunc(): void {
        let x = 5;
    }

    myFunc(): void { // ❌ تكرار نفس الميثود
        let y = 10;
    }
}

// 6) Use of undeclared variable (assignment داخل method)
export class Test6 {
    myFunc(): void {
        x = 10; // ❌ متغيّر غير معرّف
    }
}

// 7) ngIf بلا CommonModule في standalone component
@Component({
    selector: 'ex-common',
    standalone: true,
    imports: [ /* intentionally empty */ ],
    template: `
    <div *ngIf="cond">Hi</div>  <!-- ❌ يستخدم ngIf -->
  `
})
export class ExCommon {
    cond = true;
}
