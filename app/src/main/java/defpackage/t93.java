package defpackage;

import android.text.TextUtils;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class t93 {
    private final yo2 a;

    public t93(yo2 yo2Var) {
        this.a = yo2Var;
    }

    private String a(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder("+");
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (Character.isDigit(charAt)) {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }

    public void b(s93 s93Var) {
        if (s93Var == null) {
            return;
        }
        this.a.b("Chat.UserInfoData", s93Var);
        if (!TextUtils.isEmpty(s93Var.t)) {
            this.a.putString("full_name", s93Var.t);
            String[] split = s93Var.t.split(" ");
            if (split.length == 2) {
                this.a.putString("name", split[0]);
                this.a.putString("middle_name", null);
                this.a.putString("last_name", split[1]);
            } else if (split.length == 3) {
                this.a.putString("name", split[0]);
                this.a.putString("middle_name", split[1]);
                this.a.putString("last_name", split[2]);
            } else {
                this.a.putString("name", s93Var.t);
                this.a.putString("middle_name", null);
                this.a.putString("last_name", null);
            }
        }
        if (!TextUtils.isEmpty(s93Var.v)) {
            this.a.putString("phone", a(s93Var.v));
        }
        if (TextUtils.isEmpty(s93Var.u)) {
            return;
        }
        this.a.putString("email", s93Var.u);
    }
}
