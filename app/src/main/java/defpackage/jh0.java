package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class jh0 {
    private final Context a;
    private final yo2 b;

    public jh0(Context context, yo2 yo2Var) {
        this.a = context;
        this.b = yo2Var;
    }

    public boolean a() {
        int b = b();
        return b != 1 ? b == 2 : et1.a(this.a) == 4;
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
