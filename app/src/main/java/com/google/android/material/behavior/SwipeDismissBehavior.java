package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.ix2;
import defpackage.j1;
import defpackage.m1;
import defpackage.qx2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    qx2 m;
    private boolean n;
    private boolean o;
    private boolean q;
    private float p = 0.0f;
    int r = 2;
    float s = 0.5f;
    float t = 0.0f;
    float u = 0.5f;
    private final qx2.c v = new a();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends qx2.c {
        private int a;
        private int b = -1;

        a() {
        }

        private boolean n(View view, float f) {
            if (f == 0.0f) {
                return Math.abs(view.getLeft() - this.a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.s);
            }
            boolean z = ix2.C(view) == 1;
            int i = SwipeDismissBehavior.this.r;
            if (i == 2) {
                return true;
            }
            if (i == 0) {
                return z ? f < 0.0f : f > 0.0f;
            }
            if (i == 1) {
                if (z) {
                    return f > 0.0f;
                }
                if (f < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        @Override // qx2.c
        public int a(View view, int i, int i2) {
            int width;
            int width2;
            int width3;
            boolean z = ix2.C(view) == 1;
            int i3 = SwipeDismissBehavior.this.r;
            if (i3 == 0) {
                if (z) {
                    width = this.a - view.getWidth();
                    width2 = this.a;
                } else {
                    width = this.a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i3 != 1) {
                width = this.a - view.getWidth();
                width2 = view.getWidth() + this.a;
            } else if (z) {
                width = this.a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.a - view.getWidth();
                width2 = this.a;
            }
            return SwipeDismissBehavior.L(width, i, width2);
        }

        @Override // qx2.c
        public int b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // qx2.c
        public int d(View view) {
            return view.getWidth();
        }

        @Override // qx2.c
        public void i(View view, int i) {
            this.b = i;
            this.a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior.this.o = true;
                parent.requestDisallowInterceptTouchEvent(true);
                SwipeDismissBehavior.this.o = false;
            }
        }

        @Override // qx2.c
        public void j(int i) {
            SwipeDismissBehavior.this.getClass();
        }

        @Override // qx2.c
        public void k(View view, int i, int i2, int i3, int i4) {
            float width = view.getWidth() * SwipeDismissBehavior.this.t;
            float width2 = view.getWidth() * SwipeDismissBehavior.this.u;
            float abs = Math.abs(i - this.a);
            if (abs <= width) {
                view.setAlpha(1.0f);
            } else if (abs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.K(0.0f, 1.0f - SwipeDismissBehavior.N(width, width2, abs), 1.0f));
            }
        }

        @Override // qx2.c
        public void l(View view, float f, float f2) {
            int i;
            boolean z;
            this.b = -1;
            int width = view.getWidth();
            if (n(view, f)) {
                if (f >= 0.0f) {
                    int left = view.getLeft();
                    int i2 = this.a;
                    if (left >= i2) {
                        i = i2 + width;
                        z = true;
                    }
                }
                i = this.a - width;
                z = true;
            } else {
                i = this.a;
                z = false;
            }
            if (SwipeDismissBehavior.this.m.P(i, view.getTop())) {
                ix2.i0(view, new c(view, z));
            } else if (z) {
                SwipeDismissBehavior.this.getClass();
            }
        }

        @Override // qx2.c
        public boolean m(View view, int i) {
            int i2 = this.b;
            return (i2 == -1 || i2 == i) && SwipeDismissBehavior.this.J(view);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements m1 {
        b() {
        }

        @Override // defpackage.m1
        public boolean a(View view, m1.a aVar) {
            if (!SwipeDismissBehavior.this.J(view)) {
                return false;
            }
            boolean z = ix2.C(view) == 1;
            int i = SwipeDismissBehavior.this.r;
            ix2.a0(view, (!(i == 0 && z) && (i != 1 || z)) ? view.getWidth() : -view.getWidth());
            view.setAlpha(0.0f);
            SwipeDismissBehavior.this.getClass();
            return true;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private class c implements Runnable {
        private final View m;
        private final boolean n;

        c(View view, boolean z) {
            this.m = view;
            this.n = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            qx2 qx2Var = SwipeDismissBehavior.this.m;
            if (qx2Var != null && qx2Var.n(true)) {
                ix2.i0(this.m, this);
            } else if (this.n) {
                SwipeDismissBehavior.this.getClass();
            }
        }
    }

    static float K(float f, float f2, float f3) {
        return Math.min(Math.max(f, f2), f3);
    }

    static int L(int i, int i2, int i3) {
        return Math.min(Math.max(i, i2), i3);
    }

    private void M(ViewGroup viewGroup) {
        if (this.m == null) {
            this.m = this.q ? qx2.o(viewGroup, this.p, this.v) : qx2.p(viewGroup, this.v);
        }
    }

    static float N(float f, float f2, float f3) {
        return (f3 - f) / (f2 - f);
    }

    private void R(View view) {
        ix2.k0(view, 1048576);
        if (J(view)) {
            ix2.m0(view, j1.a.y, null, new b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean H(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.m == null) {
            return false;
        }
        if (this.o && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.m.G(motionEvent);
        return true;
    }

    public boolean J(View view) {
        return true;
    }

    public void O(float f) {
        this.u = K(0.0f, f, 1.0f);
    }

    public void P(float f) {
        this.t = K(0.0f, f, 1.0f);
    }

    public void Q(int i) {
        this.r = i;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean o(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z = this.n;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z = coordinatorLayout.F(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.n = z;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.n = false;
        }
        if (z) {
            M(coordinatorLayout);
            if (!this.o && this.m.Q(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean p(CoordinatorLayout coordinatorLayout, View view, int i) {
        boolean p = super.p(coordinatorLayout, view, i);
        if (ix2.A(view) == 0) {
            ix2.A0(view, 1);
            R(view);
        }
        return p;
    }
}
