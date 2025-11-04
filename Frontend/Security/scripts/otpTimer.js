function startOtpCountdown(elementId, seconds) {
  let remaining = seconds;
  const el = document.getElementById(elementId);
  const interval = setInterval(() => {
    const min = Math.floor(remaining / 60);
    const sec = remaining % 60;
    el.textContent = `⏳ OTP expires in ${min}:${sec.toString().padStart(2, "0")}`;
    remaining--;
    if (remaining < 0) {
      clearInterval(interval);
      el.textContent = "❌ OTP expired. Please request again.";
    }
  }, 1000);
}
