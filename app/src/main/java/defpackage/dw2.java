package defpackage;

import android.text.TextUtils;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class dw2 {
    private final wd2 a;

    public dw2(wd2 wd2Var) {
        this.a = wd2Var;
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

    public void b(cw2 cw2Var) {
        if (cw2Var == null) {
            return;
        }
        this.a.b("Chat.UserInfoData", cw2Var);
        if (!TextUtils.isEmpty(cw2Var.t)) {
            this.a.putString("full_name", cw2Var.t);
            String[] split = cw2Var.t.split(" ");
            if (split.length == 2) {
                this.a.putString("name", split[0]);
                this.a.putString("middle_name", null);
                this.a.putString("last_name", split[1]);
            } else if (split.length == 3) {
                this.a.putString("name", split[0]);
                this.a.putString("middle_name", split[1]);
                this.a.putString("last_name", split[2]);
            } else {
                this.a.putString("name", cw2Var.t);
                this.a.putString("middle_name", null);
                this.a.putString("last_name", null);
            }
        }
        if (!TextUtils.isEmpty(cw2Var.v)) {
            this.a.putString("phone", a(cw2Var.v));
        }
        if (TextUtils.isEmpty(cw2Var.u)) {
            return;
        }
        this.a.putString("email", cw2Var.u);
    }
}
