import { Component } from '@angular/core';

@Component({
  selector: 'app-dup-selector', // ❌ نفس السيليكتور الموجود في A
  template: `<p>Second component</p>`,
  standalone: true
})
export class DuplicateSelectorBComponent { }