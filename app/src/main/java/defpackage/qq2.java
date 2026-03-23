package defpackage;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class qq2 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    private static qq2 w;
    private static qq2 x;
    private final View m;
    private final CharSequence n;
    private final int o;
    private final Runnable p = new Runnable() { // from class: oq2
        @Override // java.lang.Runnable
        public final void run() {
            qq2.this.h(false);
        }
    };
    private final Runnable q = new Runnable() { // from class: pq2
        @Override // java.lang.Runnable
        public final void run() {
            qq2.this.d();
        }
    };
    private int r;
    private int s;
    private sq2 t;
    private boolean u;
    private boolean v;

    private qq2(View view, CharSequence charSequence) {
        this.m = view;
        this.n = charSequence;
        this.o = px2.g(ViewConfiguration.get(view.getContext()));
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

    private static void f(qq2 qq2Var) {
        qq2 qq2Var2 = w;
        if (qq2Var2 != null) {
            qq2Var2.b();
        }
        w = qq2Var;
        if (qq2Var != null) {
            qq2Var.e();
        }
    }

    public static void g(View view, CharSequence charSequence) {
        qq2 qq2Var = w;
        if (qq2Var != null && qq2Var.m == view) {
            f(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new qq2(view, charSequence);
            return;
        }
        qq2 qq2Var2 = x;
        if (qq2Var2 != null && qq2Var2.m == view) {
            qq2Var2.d();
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
            sq2 sq2Var = this.t;
            if (sq2Var != null) {
                sq2Var.c();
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
            qq2 qq2Var = x;
            if (qq2Var != null) {
                qq2Var.d();
            }
            x = this;
            this.u = z;
            sq2 sq2Var = new sq2(this.m.getContext());
            this.t = sq2Var;
            sq2Var.e(this.m, this.r, this.s, this.u, this.n);
            this.m.addOnAttachStateChangeListener(this);
            if (this.u) {
                j2 = 2500;
            } else {
                if ((ix2.O(this.m) & 1) == 1) {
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
