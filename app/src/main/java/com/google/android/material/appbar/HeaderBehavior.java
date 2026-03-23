package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.ix2;
import defpackage.sd1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class HeaderBehavior<V extends View> extends ViewOffsetBehavior<V> {
    private Runnable p;
    OverScroller q;
    private boolean r;
    private int s;
    private int t;
    private int u;
    private VelocityTracker v;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private class a implements Runnable {
        private final CoordinatorLayout m;
        private final View n;

        a(CoordinatorLayout coordinatorLayout, View view) {
            this.m = coordinatorLayout;
            this.n = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.n == null || (overScroller = HeaderBehavior.this.q) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                HeaderBehavior.this.R(this.m, this.n);
                return;
            }
            HeaderBehavior headerBehavior = HeaderBehavior.this;
            headerBehavior.T(this.m, this.n, headerBehavior.q.getCurrY());
            ix2.i0(this.n, this);
        }
    }

    public HeaderBehavior() {
        this.s = -1;
        this.u = -1;
    }

    private void M() {
        if (this.v == null) {
            this.v = VelocityTracker.obtain();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean H(androidx.coordinatorlayout.widget.CoordinatorLayout r10, android.view.View r11, android.view.MotionEvent r12) {
        /*
            r9 = this;
            int r1 = r12.getActionMasked()
            r6 = -1
            r7 = 0
            r8 = 1
            if (r1 == r8) goto L4d
            r3 = 2
            if (r1 == r3) goto L2d
            r2 = 3
            if (r1 == r2) goto L71
            r2 = 6
            if (r1 == r2) goto L13
            goto L4b
        L13:
            int r1 = r12.getActionIndex()
            if (r1 != 0) goto L1b
            r1 = 1
            goto L1c
        L1b:
            r1 = 0
        L1c:
            int r2 = r12.getPointerId(r1)
            r9.s = r2
            float r1 = r12.getY(r1)
            r2 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 + r2
            int r1 = (int) r1
            r9.t = r1
            goto L4b
        L2d:
            int r1 = r9.s
            int r1 = r12.findPointerIndex(r1)
            if (r1 != r6) goto L36
            return r7
        L36:
            float r1 = r12.getY(r1)
            int r1 = (int) r1
            int r3 = r9.t
            int r3 = r3 - r1
            r9.t = r1
            int r4 = r9.O(r11)
            r5 = 0
            r0 = r9
            r1 = r10
            r2 = r11
            r0.S(r1, r2, r3, r4, r5)
        L4b:
            r1 = 0
            goto L80
        L4d:
            android.view.VelocityTracker r1 = r9.v
            if (r1 == 0) goto L71
            r1.addMovement(r12)
            android.view.VelocityTracker r1 = r9.v
            r3 = 1000(0x3e8, float:1.401E-42)
            r1.computeCurrentVelocity(r3)
            android.view.VelocityTracker r1 = r9.v
            int r3 = r9.s
            float r5 = r1.getYVelocity(r3)
            int r1 = r9.P(r11)
            int r3 = -r1
            r4 = 0
            r0 = r9
            r1 = r10
            r2 = r11
            r0.N(r1, r2, r3, r4, r5)
            r1 = 1
            goto L72
        L71:
            r1 = 0
        L72:
            r9.r = r7
            r9.s = r6
            android.view.VelocityTracker r2 = r9.v
            if (r2 == 0) goto L80
            r2.recycle()
            r2 = 0
            r9.v = r2
        L80:
            android.view.VelocityTracker r2 = r9.v
            if (r2 == 0) goto L87
            r2.addMovement(r12)
        L87:
            boolean r2 = r9.r
            if (r2 != 0) goto L8f
            if (r1 == 0) goto L8e
            goto L8f
        L8e:
            return r7
        L8f:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.HeaderBehavior.H(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    boolean L(View view) {
        return false;
    }

    final boolean N(CoordinatorLayout coordinatorLayout, View view, int i, int i2, float f) {
        Runnable runnable = this.p;
        if (runnable != null) {
            view.removeCallbacks(runnable);
            this.p = null;
        }
        if (this.q == null) {
            this.q = new OverScroller(view.getContext());
        }
        this.q.fling(0, I(), 0, Math.round(f), 0, 0, i, i2);
        if (!this.q.computeScrollOffset()) {
            R(coordinatorLayout, view);
            return false;
        }
        a aVar = new a(coordinatorLayout, view);
        this.p = aVar;
        ix2.i0(view, aVar);
        return true;
    }

    int O(View view) {
        return -view.getHeight();
    }

    int P(View view) {
        return view.getHeight();
    }

    int Q() {
        return I();
    }

    final int S(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        return U(coordinatorLayout, view, Q() - i, i2, i3);
    }

    int T(CoordinatorLayout coordinatorLayout, View view, int i) {
        return U(coordinatorLayout, view, i, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    int U(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        int b;
        int I = I();
        if (i2 == 0 || I < i2 || I > i3 || I == (b = sd1.b(i, i2, i3))) {
            return 0;
        }
        K(b);
        return I - b;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean o(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int findPointerIndex;
        if (this.u < 0) {
            this.u = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.r) {
            int i = this.s;
            if (i == -1 || (findPointerIndex = motionEvent.findPointerIndex(i)) == -1) {
                return false;
            }
            int y = (int) motionEvent.getY(findPointerIndex);
            if (Math.abs(y - this.t) > this.u) {
                this.t = y;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.s = -1;
            int x = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            boolean z = L(view) && coordinatorLayout.F(view, x, y2);
            this.r = z;
            if (z) {
                this.t = y2;
                this.s = motionEvent.getPointerId(0);
                M();
                OverScroller overScroller = this.q;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.q.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.v;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    public HeaderBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.s = -1;
        this.u = -1;
    }

    void R(CoordinatorLayout coordinatorLayout, View view) {
    }
}
