import { Component } from '@angular/core';

@Component({
  selector: 'app-good-interp',
  template: `{{ title }}`, // ✅ property exists
  standalone: true
})
export class GoodInterpolationComponent {
  title = 'OK';
}
