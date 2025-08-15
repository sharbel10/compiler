import { Component } from '@angular/core';

@Component({
  selector: 'app-has-selector', // ✅ added selector
  standalone: true,
  template: `<p>Now it has a selector.</p>`
})
export class HasSelectorComponent {}
