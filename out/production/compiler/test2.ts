import { Component } from '@angular/core';

@Component({
    selector: "app-home",
    template: `<div>{{ title }}</div>`
})
export class HomeComponent {

    title: string = "Home Page";

    constructor(): void {}

    // Navigation Test
    public navigateDashboard(): void {
        Router.navigate("Dashboard", { queryParams: { userId: 123 } });
    }

    // State Management Test
    public login(): void {
        Store.dispatch(LoginAction);
        const auth = Store.select("authState");
    }
}

// Dummy identifiers for parser recognition
const Router = {};
const Store = {};
const Dashboard = {};
const LoginAction = {};
const authState = {};
