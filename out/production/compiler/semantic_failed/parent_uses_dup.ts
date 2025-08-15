import { Component } from '@angular/core';

@Component({
  selector: 'app-parent',
  template: `<child-comp></child-comp>`,
  standalone: true
})
export class ParentComponent { }

@Component({
  selector: 'child-comp',
  template: `<p>Child works!</p>`,
  standalone: true
})
export class ChildComponent { }

@Component({
  selector: 'child-comp', // ❌ مكرر
  template: `<p>Duplicate child!</p>`,
  standalone: true
})
export class DuplicateChildComponent { }