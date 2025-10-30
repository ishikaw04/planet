document.addEventListener("DOMContentLoaded", () => {
  const popup = document.getElementById("login-popup");
  const registerBtn = document.getElementById("registerBtn");
  const skipBtn = document.getElementById("skipBtn");
  const loginForm = document.getElementById("loginForm");
  const errorMsg = document.getElementById("loginError");

  // 初回表示時にポップアップ表示
  popup.style.display = "flex";

  // ログイン処理（非同期送信）
  loginForm.addEventListener("submit", async (e) => {
    e.preventDefault();

    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;

    const response = await fetch("/user/login", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ username, password })
    });

    const result = await response.json();

    if (result.success) {
      popup.style.display = "none"; // 成功 → ポップアップ閉じる
    } else {
      errorMsg.textContent = result.message; // 失敗 → エラー表示
    }
  });

  // 新規登録ボタン
  registerBtn.addEventListener("click", () => {
    window.location.href = "/user/register";
  });

  // スキップボタン
  skipBtn.addEventListener("click", () => {
    popup.style.display = "none";
  });
});