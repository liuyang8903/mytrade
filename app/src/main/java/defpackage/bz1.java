package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class bz1 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    private final View m;
    private ViewTreeObserver n;
    private final Runnable o;

    private bz1(View view, Runnable runnable) {
        this.m = view;
        this.n = view.getViewTreeObserver();
        this.o = runnable;
    }

    public static bz1 a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        bz1 bz1Var = new bz1(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(bz1Var);
        view.addOnAttachStateChangeListener(bz1Var);
        return bz1Var;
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
