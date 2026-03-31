package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.animation.PathInterpolator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class bi1 {
    private final TimeInterpolator a = new PathInterpolator(0.1f, 0.1f, 0.0f, 1.0f);
    protected final View b;
    protected final int c;
    protected final int d;
    protected final int e;
    private kb f;

    public bi1(View view) {
        this.b = view;
        Context context = view.getContext();
        this.c = rm1.f(context, m92.X, 300);
        this.d = rm1.f(context, m92.b0, 150);
        this.e = rm1.f(context, m92.a0, 100);
    }

    public float a(float f) {
        return this.a.getInterpolation(f);
    }

    protected kb b() {
        if (this.f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        kb kbVar = this.f;
        this.f = null;
        return kbVar;
    }

    public kb c() {
        kb kbVar = this.f;
        this.f = null;
        return kbVar;
    }

    protected void d(kb kbVar) {
        this.f = kbVar;
    }

    protected kb e(kb kbVar) {
        if (this.f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        kb kbVar2 = this.f;
        this.f = kbVar;
        return kbVar2;
    }
}
