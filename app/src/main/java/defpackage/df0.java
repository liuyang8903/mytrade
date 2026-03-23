package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class df0 {
    private final Context a;
    private final wd2 b;

    public df0(Context context, wd2 wd2Var) {
        this.a = context;
        this.b = wd2Var;
    }

    public boolean a() {
        int b = b();
        return b != 1 ? b == 2 : um1.a(this.a) == 4;
    }

    public int b() {
        return this.b.getInt("Chat.DownloadPolicy", 2);
    }

    public void c(int i) {
        if (i < 0) {
            i = 0;
        }
        if (i > 2) {
            i = 2;
        }
        this.b.putInt("Chat.DownloadPolicy", i);
    }
}
