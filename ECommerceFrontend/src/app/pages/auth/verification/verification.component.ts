import { Component } from '@angular/core';

@Component({
  selector: 'app-verification',
  templateUrl: './verification.component.html',
  styleUrls: ['./verification.component.css'],
})
export class VerificationComponent {
  otpArray: string[] = Array(5).fill('');
  otpValues: string[] = [];

  onInput(event: Event, index: number): void {
    console.log(this.otpValues);
    const input = event.target as HTMLInputElement;

    if (input.value.length > 1) {
      input.value = input.value.slice(0, 1);
    }

    // Move declaration + usage inside the same block
    if (typeof document !== 'undefined') {
      const nextInput = document.querySelectorAll('.otp-input')[
        index + 1
      ] as HTMLInputElement;

      if (input.value.length === 1 && index < this.otpArray.length - 1) {
        nextInput?.focus();
      } else if (index === this.otpArray.length - 1) {
        input.blur();
      }
    }

    // Optionally, handle backspace
    if (input.value.length === 0 && index > 0) {
      if (typeof document !== 'undefined') {
        const prevInput = document.querySelectorAll('.otp-input')[
          index - 1
        ] as HTMLInputElement;
        prevInput?.focus();
      }
    }
  }
}
