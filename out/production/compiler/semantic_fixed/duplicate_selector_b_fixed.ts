import { Component } from '@angular/core';

@Component({
  selector: 'app-dup-b', // ✅ unique
  template: `<p>B</p>`,
  standalone: true
})
export class BComponentFixed {}
