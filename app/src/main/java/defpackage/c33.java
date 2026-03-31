package defpackage;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class c33 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    private static c33 w;
    private static c33 x;
    private final View m;
    private final CharSequence n;
    private final int o;
    private final Runnable p = new Runnable() { // from class: a33
        @Override // java.lang.Runnable
        public final void run() {
            c33.this.h(false);
        }
    };
    private final Runnable q = new Runnable() { // from class: b33
        @Override // java.lang.Runnable
        public final void run() {
            c33.this.d();
        }
    };
    private int r;
    private int s;
    private e33 t;
    private boolean u;
    private boolean v;

    private c33(View view, CharSequence charSequence) {
        this.m = view;
        this.n = charSequence;
        this.o = gb3.g(ViewConfiguration.get(view.getContext()));
        c();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    private void b() {
        this.m.removeCallbacks(this.p);
    }

    private void c() {
        this.v = true;
    }

    private void e() {
        this.m.postDelayed(this.p, ViewConfiguration.getLongPressTimeout());
    }

    private static void f(c33 c33Var) {
        c33 c33Var2 = w;
        if (c33Var2 != null) {
            c33Var2.b();
        }
        w = c33Var;
        if (c33Var != null) {
            c33Var.e();
        }
    }

    public static void g(View view, CharSequence charSequence) {
        c33 c33Var = w;
        if (c33Var != null && c33Var.m == view) {
            f(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new c33(view, charSequence);
            return;
        }
        c33 c33Var2 = x;
        if (c33Var2 != null && c33Var2.m == view) {
            c33Var2.d();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    private boolean i(MotionEvent motionEvent) {
        int x2 = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (!this.v && Math.abs(x2 - this.r) <= this.o && Math.abs(y - this.s) <= this.o) {
            return false;
        }
        this.r = x2;
        this.s = y;
        this.v = false;
        return true;
    }

    void d() {
        if (x == this) {
            x = null;
            e33 e33Var = this.t;
            if (e33Var != null) {
                e33Var.c();
                this.t = null;
                c();
                this.m.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (w == this) {
            f(null);
        }
        this.m.removeCallbacks(this.q);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(boolean z) {
        long longPressTimeout;
        long j;
        long j2;
        if (this.m.isAttachedToWindow()) {
            f(null);
            c33 c33Var = x;
            if (c33Var != null) {
                c33Var.d();
            }
            x = this;
            this.u = z;
            e33 e33Var = new e33(this.m.getContext());
            this.t = e33Var;
            e33Var.e(this.m, this.r, this.s, this.u, this.n);
            this.m.addOnAttachStateChangeListener(this);
            if (this.u) {
                j2 = 2500;
            } else {
                if ((ab3.J(this.m) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 15000;
                }
                j2 = j - longPressTimeout;
            }
            this.m.removeCallbacks(this.q);
            this.m.postDelayed(this.q, j2);
        }
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.t != null && this.u) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.m.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                c();
                d();
            }
        } else if (this.m.isEnabled() && this.t == null && i(motionEvent)) {
            f(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.r = view.getWidth() / 2;
        this.s = view.getHeight() / 2;
        h(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        d();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }
}
