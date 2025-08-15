import { Component } from '@angular/core';

@Component({
  // ❌ مفقود الـ selector
  standalone: true,
  template: `<h1>Hello</h1>`
})
export class MissingSelectorComponent { }