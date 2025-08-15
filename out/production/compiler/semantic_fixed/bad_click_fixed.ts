import { Component } from '@angular/core';

@Component({
  selector: 'app-good-click',
  template: `<button (click)="doThing()">Run</button>`,
  standalone: true
})
export class GoodClickComponent {
  doThing(): void {}
}