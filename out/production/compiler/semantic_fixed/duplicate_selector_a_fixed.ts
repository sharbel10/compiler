import { Component } from '@angular/core';

@Component({
  selector: 'app-dup-a', // ✅ unique
  template: `<p>A</p>`,
  standalone: true
})
export class AComponentFixed {}
