import { Component } from '@angular/core';

@Component({
  selector: 'app-bad-click',
  template: `<button (click)="doThing()">Run</button>`,
  standalone: true
})
export class BadClickComponent {
  // لا يوجد method باسم doThing()
}