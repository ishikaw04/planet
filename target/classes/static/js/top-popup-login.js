document.addEventListener("DOMContentLoaded", () => {
  const popup = document.getElementById("popup-overlay");
  const skipBtn = document.getElementById("skip-btn");
  const loginForm = document.getElementById("loginForm");
  const loginError = document.getElementById("loginError");

  if (skipBtn) {
    skipBtn.addEventListener("click", () => popup.style.display = "none");
  }

  if (loginForm) {
    loginForm.addEventListener("submit", async (e) => {
      e.preventDefault();

      const formData = {
        username: loginForm.username.value,
        password: loginForm.password.value
      };

      try {
        const response = await fetch('/user/login', {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify(formData)
        });

        if (response.ok) {
          const result = await response.json();
          if (result.success) {
            popup.style.display = 'none';
            alert("ログイン成功！TOP画面が更新されました。");
          } else {
            loginError.textContent = result.message || "ユーザー名またはパスワードが間違っています。";
          }
        } else {
          loginError.textContent = "サーバーエラーが発生しました。";
        }
      } catch (err) {
        console.error(err);
        loginError.textContent = "通信エラーが発生しました。";
      }
    });
  }
});
