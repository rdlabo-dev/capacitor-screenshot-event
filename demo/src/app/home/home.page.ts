import {Component, inject, NgZone} from '@angular/core';
import {FormsModule} from '@angular/forms';
import {
  IonHeader,
  IonToolbar,
  IonTitle,
  IonContent,
  IonList,
  IonItem,
  IonLabel,
  IonToggle, IonIcon
} from '@ionic/angular/standalone';
import { ScreenshotEvent } from '@rdlabo/capacitor-screenshot-event';
import {addIcons} from 'ionicons';
import {checkmarkCircle} from 'ionicons/icons';


@Component({
  selector: 'app-home',
  templateUrl: 'home.page.html',
  styleUrls: ['home.page.scss'],
  imports: [IonHeader, IonToolbar, IonTitle, IonContent, IonList, IonItem, IonLabel, IonToggle, FormsModule, IonIcon],
})
export class HomePage {
    isEnabled = false;
    didNoticed = false;
    private readonly zone = inject(NgZone);
    constructor() {
        ScreenshotEvent.addListener('userDidTakeScreenshot', () => {
            this.zone.run(() => (this.didNoticed = true));
        });
        addIcons({ checkmarkCircle });
    }

    initialize(event: CustomEvent): void {
        this.didNoticed = false;
        if (event.detail.checked) {
            ScreenshotEvent.startWatchEvent().then(() => console.log('startWatchEvent'))
        } else {
            ScreenshotEvent.removeWatchEvent();
        }
    }
}
