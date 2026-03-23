package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.Log;
import android.view.View;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class uc1 {
    private final TimeInterpolator a;
    protected final View b;
    protected final int c;
    protected final int d;
    protected final int e;
    private gb f;

    public uc1(View view) {
        this.b = view;
        Context context = view.getContext();
        this.a = qg1.g(context, c02.i0, mt1.a(0.0f, 0.0f, 0.0f, 1.0f));
        this.c = qg1.f(context, c02.X, 300);
        this.d = qg1.f(context, c02.b0, 150);
        this.e = qg1.f(context, c02.a0, 100);
    }

    public float a(float f) {
        return this.a.getInterpolation(f);
    }

    protected gb b() {
        if (this.f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        gb gbVar = this.f;
        this.f = null;
        return gbVar;
    }

    public gb c() {
        gb gbVar = this.f;
        this.f = null;
        return gbVar;
    }

    protected void d(gb gbVar) {
        this.f = gbVar;
    }

    protected gb e(gb gbVar) {
        if (this.f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        gb gbVar2 = this.f;
        this.f = gbVar;
        return gbVar2;
    }
}
