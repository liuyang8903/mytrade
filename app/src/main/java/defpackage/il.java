package defpackage;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class il implements b22, u2 {
    private WeakReference a;
    private final Context b;

    public il(Context context) {
        this.b = context;
    }

    @Override // defpackage.b22
    public boolean a(String str) {
        return c22.a(this.b, str);
    }

    @Override // defpackage.b22
    public boolean b(String[] strArr, int i) {
        return c22.c((Activity) this.a.get(), strArr, i);
    }

    @Override // defpackage.b22
    public boolean c() {
        return i80.a(this.b, "android.permission.POST_NOTIFICATIONS") == 0;
    }

    @Override // defpackage.b22
    public boolean d() {
        return i80.a(this.b, "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    @Override // defpackage.u2
    public void f(Activity activity) {
        this.a = new WeakReference(activity);
    }
}
