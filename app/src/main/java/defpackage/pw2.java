package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ListView;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class pw2 implements View.OnTouchListener {
    private ListView m;
    private int n;
    private int o;
    private int p;
    private float q;
    private float r;
    private VelocityTracker t;
    private int s = -1;
    private int u = 0;
    private float v = 0.0f;
    private int w = 0;
    private boolean x = true;
    private boolean y = false;

    public pw2(ListView listView) {
        this.n = 16;
        this.o = 32;
        if (listView == null) {
            return;
        }
        this.m = listView;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(listView.getContext());
        if (viewConfiguration != null) {
            this.p = viewConfiguration.getScaledTouchSlop();
            this.n = viewConfiguration.getScaledMinimumFlingVelocity() * 16;
            this.o = viewConfiguration.getScaledMaximumFlingVelocity();
        }
    }

    private void b() {
        VelocityTracker velocityTracker = this.t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.t = null;
        }
        this.q = 0.0f;
        this.r = 0.0f;
        this.u = 0;
    }

    private void e() {
        if (this.t == null) {
            return;
        }
        k(0);
        b();
    }

    protected void a(MotionEvent motionEvent) {
        ListView listView = this.m;
        if (listView == null) {
            return;
        }
        listView.requestDisallowInterceptTouchEvent(true);
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setAction((motionEvent.getActionIndex() << 8) | 3);
        this.m.onTouchEvent(obtain);
        obtain.recycle();
    }

    protected final int c() {
        return this.s;
    }

    protected int d() {
        return this.u;
    }

    protected boolean f(MotionEvent motionEvent) {
        if (this.m == null) {
            return false;
        }
        Rect rect = new Rect();
        int childCount = this.m.getChildCount();
        int[] iArr = new int[2];
        this.m.getLocationOnScreen(iArr);
        int rawX = ((int) motionEvent.getRawX()) - iArr[0];
        int rawY = ((int) motionEvent.getRawY()) - iArr[1];
        for (int i = 0; i < childCount; i++) {
            View childAt = this.m.getChildAt(i);
            childAt.getHitRect(rect);
            if (rect.contains(rawX, rawY)) {
                if (this.s != i && j(childAt, motionEvent)) {
                    this.q = motionEvent.getRawX();
                    this.r = motionEvent.getRawY();
                    this.s = this.m.getPositionForView(childAt);
                    VelocityTracker obtain = VelocityTracker.obtain();
                    this.t = obtain;
                    obtain.addMovement(motionEvent);
                }
                return false;
            }
        }
        if (this.s != -1) {
            a(motionEvent);
        }
        k(2);
        return false;
    }

    protected boolean g(MotionEvent motionEvent) {
        if (this.m == null) {
            return false;
        }
        VelocityTracker velocityTracker = this.t;
        if (velocityTracker == null) {
            k(2);
            return false;
        }
        velocityTracker.addMovement(motionEvent);
        float rawX = this.q - motionEvent.getRawX();
        float rawY = this.r - motionEvent.getRawY();
        if (rawX > this.p && this.x && Math.abs(rawY) < Math.abs(rawX) / 2.0f && this.u == 0) {
            this.u = 1;
        }
        if ((-rawX) > this.p && this.y && Math.abs(rawY) < Math.abs(rawX) / 2.0f && this.u == 0) {
            this.u = 2;
        }
        if (this.u == 1 || (this.v < o() && this.x)) {
            a(motionEvent);
        }
        if (this.u == 2 || ((-this.v) > o() && this.y)) {
            a(motionEvent);
        }
        if (this.u == 0) {
            return false;
        }
        if (this.s != -1) {
            k(1);
            n(this.m.getWidth() * (1.0f - Math.max(0.0f, Math.min(1.0f, rawX / (this.m.getWidth() / 2)))), 0L);
        }
        return true;
    }

    protected boolean h(MotionEvent motionEvent) {
        if (this.m == null) {
            return false;
        }
        int i = this.w;
        if (i == 2 || i == 4) {
            k(0);
            a(motionEvent);
        }
        VelocityTracker velocityTracker = this.t;
        if (velocityTracker == null) {
            return false;
        }
        velocityTracker.addMovement(motionEvent);
        this.t.computeCurrentVelocity(1000);
        float rawX = motionEvent.getRawX() - this.q;
        float xVelocity = this.t.getXVelocity();
        float abs = Math.abs(xVelocity);
        float abs2 = Math.abs(this.t.getYVelocity());
        boolean z = true;
        boolean z2 = (-rawX) > ((float) (this.m.getWidth() / 6)) && this.u == 1;
        if (rawX <= this.m.getWidth() / 6 || this.u != 2) {
            if (this.n > abs || abs > this.o || abs2 >= abs || this.u == 0) {
                z = z2;
            } else {
                if ((xVelocity < 0.0f) != (rawX < 0.0f)) {
                    z = false;
                }
            }
        }
        if (!z || this.s == -1) {
            k(0);
        } else {
            k(4);
        }
        b();
        return false;
    }

    protected void i(int i) {
        if (i == 0) {
            m(0L);
        } else if (i == 2) {
            m(0L);
        } else {
            if (i != 4) {
                return;
            }
            n(0.0f, 0L);
        }
    }

    protected boolean j(View view, MotionEvent motionEvent) {
        k(2);
        m(0L);
        return true;
    }

    protected void k(int i) {
        if (i == 0) {
            this.s = -1;
            i(i);
        } else if (i == 1) {
            i(i);
        } else if (i != 2) {
            if (i == 4) {
                i(i);
            }
        } else if (this.s == -1) {
            return;
        } else {
            i(i);
        }
        this.w = i;
    }

    public void l(boolean z, boolean z2) {
        this.x = z;
        this.y = z2;
    }

    protected void m(long j) {
        if (this.m != null) {
            n(r0.getWidth(), j);
        }
    }

    protected void n(float f, long j) {
        this.v = f;
    }

    protected float o() {
        if (this.m != null) {
            return r0.getWidth() / 2;
        }
        return 0.0f;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            return f(motionEvent);
        }
        if (actionMasked == 1) {
            return h(motionEvent);
        }
        if (actionMasked == 2) {
            return g(motionEvent);
        }
        if (actionMasked != 3) {
            return false;
        }
        e();
        return false;
    }
}
