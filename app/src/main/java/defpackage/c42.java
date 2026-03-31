package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f;
import defpackage.bf3;
import java.util.List;
import net.metaquotes.channels.CustomScrollView;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class c42 extends PopupWindow {
    private final Activity a;
    private l80 b;
    private CustomScrollView c;
    private LinearLayout d;
    private FrameLayout e;
    private RecyclerView f;
    private View g;
    private RecyclerView h;
    private qy1 i;
    private final gk1 j;
    private ob1 k;
    private float l;
    private final RecyclerView.y m;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends RecyclerView.y {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
            return true;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements qy1 {
        b() {
        }

        @Override // defpackage.qy1
        public /* synthetic */ void a(Object obj) {
            py1.b(this, obj);
        }

        @Override // defpackage.qy1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(n80 n80Var) {
            c42.this.j.m(n80Var);
            c42.this.dismiss();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c extends AnimatorListenerAdapter {
        final /* synthetic */ p11 a;

        c(p11 p11Var) {
            this.a = p11Var;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            p11 p11Var = this.a;
            if (p11Var != null) {
                p11Var.a();
            }
        }
    }

    public c42(Activity activity, gk1 gk1Var) {
        super(-1, -1);
        this.m = new a();
        setInputMethodMode(2);
        this.a = activity;
        this.j = gk1Var;
        l();
    }

    private void A() {
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this.c, "scrollY", (int) (this.d.getBottom() - nl1.c()));
        ofInt.setDuration(400L);
        ofInt.setInterpolator(new LinearInterpolator());
        ofInt.start();
    }

    private void B(View view, float f, int i) {
        C(view, f, i, null);
    }

    private void C(final View view, float f, int i, p11 p11Var) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(view.getY(), view.getY() + f);
        ofFloat.setInterpolator(new DecelerateInterpolator());
        ofFloat.setDuration(i);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: b42
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                view.setY(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        ofFloat.addListener(new c(p11Var));
        ofFloat.start();
    }

    private void h(View view) {
        view.setOnClickListener(null);
        view.setOnLongClickListener(null);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                h(viewGroup.getChildAt(i));
            }
        }
    }

    private void i() {
        RecyclerView recyclerView = this.h;
        if (recyclerView != null) {
            recyclerView.k(this.m);
        }
    }

    private void j() {
        RecyclerView recyclerView = this.h;
        if (recyclerView != null) {
            recyclerView.c1(this.m);
        }
    }

    private void k() {
        Activity activity;
        if (Build.VERSION.SDK_INT < 31 || (activity = this.a) == null) {
            return;
        }
        activity.getWindow().getDecorView().setRenderEffect(null);
    }

    private void l() {
        m();
        setFocusable(true);
        setClippingEnabled(false);
    }

    private void m() {
        CustomScrollView customScrollView = (CustomScrollView) LayoutInflater.from(this.a).inflate(za2.i, (ViewGroup) null, false);
        this.c = customScrollView;
        setContentView(customScrollView);
        this.c.findViewById(ma2.k0).setOnClickListener(new View.OnClickListener() { // from class: x32
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c42.this.n(view);
            }
        });
        this.d = (LinearLayout) this.c.findViewById(ma2.o0);
        this.e = (FrameLayout) this.c.findViewById(ma2.K1);
        this.b = new l80();
        RecyclerView recyclerView = (RecyclerView) this.c.findViewById(ma2.n3);
        this.f = recyclerView;
        recyclerView.h(new f(this.a, 1));
        this.f.setNestedScrollingEnabled(false);
        this.f.setAdapter(this.b);
        this.b.Z(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o() {
        super.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p() {
        k();
        View view = this.g;
        if (view != null) {
            view.setVisibility(0);
        }
        this.c.post(new Runnable() { // from class: a42
            @Override // java.lang.Runnable
            public final void run() {
                c42.this.o();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        h(this.e);
        A();
        z();
        y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(View view, View view2, List list) {
        this.b.S(list);
        t(view, view2);
    }

    private void s() {
        gk1 gk1Var;
        if (this.k != null && (gk1Var = this.j) != null) {
            gk1Var.k().p(this.k);
        }
        j();
        p5.h(this.f, 100);
        C(this.d, -this.l, 100, new p11() { // from class: w32
            @Override // defpackage.p11
            public final void a() {
                c42.this.p();
            }
        });
    }

    private void t(View view, View view2) {
        this.g = view;
        ViewParent parent = view.getParent();
        if (parent instanceof RecyclerView) {
            this.h = (RecyclerView) parent;
            i();
            float y = view.getY();
            int[] iArr = new int[2];
            this.h.getLocationOnScreen(iArr);
            float f = iArr[1];
            float height = ((View) view.getParent()).getHeight() + f;
            if (view2.getParent() != null) {
                ((ViewGroup) view2.getParent()).removeView(view2);
            }
            this.e.addView(view2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
            marginLayoutParams.topMargin = 0;
            view2.setLayoutParams(marginLayoutParams);
            view2.setX(view.getX());
            float f2 = y + f;
            this.d.setY(f2);
            setWidth(view.getWidth());
            this.c.measure(View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            if (this.d.getMeasuredHeight() > height && f2 < 0.0f) {
                this.c.setStartPosition((int) (this.d.getY() - (y - f)));
            }
            this.l = 0.0f;
            float y2 = this.d.getY();
            float y3 = this.d.getY() + this.d.getMeasuredHeight();
            int dimensionPixelSize = view.getContext().getResources().getDimensionPixelSize(z92.g);
            this.f.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            float measuredHeight = this.f.getMeasuredHeight() + (dimensionPixelSize * 2);
            if (this.d.getMeasuredHeight() > height) {
                float f3 = dimensionPixelSize;
                if (this.l + y3 > height - f3) {
                    this.l = (height - y3) - f3;
                }
                if ((y3 - measuredHeight) + this.l < 0.0f) {
                    this.l = measuredHeight - y3;
                }
            } else if (y3 > height) {
                this.l = (height - y3) - dimensionPixelSize;
            } else if (y2 < 0.0f) {
                this.l = Math.abs(0.0f - y2);
            }
            B(this.d, this.l, 400);
            showAtLocation(this.h, 5, 0, 0);
            view.setVisibility(4);
            w();
            this.c.post(new Runnable() { // from class: z32
                @Override // java.lang.Runnable
                public final void run() {
                    c42.this.q();
                }
            });
        }
    }

    private void w() {
        Activity activity;
        RenderEffect createBlurEffect;
        if (Build.VERSION.SDK_INT < 31 || (activity = this.a) == null) {
            return;
        }
        View decorView = activity.getWindow().getDecorView();
        createBlurEffect = RenderEffect.createBlurEffect(30.0f, 30.0f, Shader.TileMode.MIRROR);
        decorView.setRenderEffect(createBlurEffect);
    }

    private void x(boolean z) {
        Window window;
        Activity activity = this.a;
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        dg3 dg3Var = new dg3(window, window.getDecorView());
        if (z) {
            dg3Var.e(bf3.p.e());
        } else {
            dg3Var.a(bf3.p.e() | bf3.p.b());
        }
    }

    private void y() {
        p5.B(this.f, 200);
    }

    private void z() {
        this.d.animate().scaleX(1.0f).scaleY(1.0f).setDuration(200L).start();
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        x(true);
        s();
    }

    public c42 u(qy1 qy1Var) {
        this.i = qy1Var;
        return this;
    }

    public void v(final View view, final View view2) {
        ob1 a2 = oc3.a(view);
        this.k = a2;
        if (a2 == null) {
            return;
        }
        x(false);
        this.j.n(this.i);
        this.j.k().j(this.k, new zx1() { // from class: y32
            @Override // defpackage.zx1
            public final void d(Object obj) {
                c42.this.r(view, view2, (List) obj);
            }
        });
    }
}
