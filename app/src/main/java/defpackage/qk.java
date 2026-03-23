package defpackage;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class qk implements tt1, b3 {
    private WeakReference a;
    private final Context b;

    public qk(Context context) {
        this.b = context;
    }

    @Override // defpackage.tt1
    public boolean a(String str) {
        return wt1.a(this.b, str);
    }

    @Override // defpackage.tt1
    public boolean b(String[] strArr, int i) {
        return wt1.c((Activity) this.a.get(), strArr, i);
    }

    @Override // defpackage.tt1
    public boolean c() {
        return c70.a(this.b, "android.permission.POST_NOTIFICATIONS") == 0;
    }

    @Override // defpackage.tt1
    public boolean d() {
        return c70.a(this.b, "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    @Override // defpackage.b3
    public void f(Activity activity) {
        this.a = new WeakReference(activity);
    }
}
