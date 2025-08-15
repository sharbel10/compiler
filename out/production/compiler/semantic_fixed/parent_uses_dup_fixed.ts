import { Component } from '@angular/core';
import { AComponentFixed } from './duplicate_selector_a_fixed';
import { BComponentFixed } from './duplicate_selector_b_fixed';

@Component({
  selector: 'app-parent-fixed',
  standalone: true,
  imports: [AComponentFixed, BComponentFixed],
  template: `
    <app-dup-a></app-dup-a>
    <app-dup-b></app-dup-b>
  `
})
export class ParentComponentFixed {}
