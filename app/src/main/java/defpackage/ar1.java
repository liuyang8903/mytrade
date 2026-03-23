package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ar1 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    private final View m;
    private ViewTreeObserver n;
    private final Runnable o;

    private ar1(View view, Runnable runnable) {
        this.m = view;
        this.n = view.getViewTreeObserver();
        this.o = runnable;
    }

    public static ar1 a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        ar1 ar1Var = new ar1(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(ar1Var);
        view.addOnAttachStateChangeListener(ar1Var);
        return ar1Var;
    }

    public void b() {
        if (this.n.isAlive()) {
            this.n.removeOnPreDrawListener(this);
        } else {
            this.m.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.m.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.o.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.n = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}
