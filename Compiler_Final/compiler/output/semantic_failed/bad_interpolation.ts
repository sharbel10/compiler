import { Component } from '@angular/core';

@Component({
  selector: 'app-bad-interp',
  template: `{{ notDefinedHere }}`, // ❌ غير معرف في الكلاس
  standalone: true
})
export class BadInterpolationComponent {
  // لا يوجد حقل/خاصية باسم notDefinedHere
}