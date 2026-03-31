package defpackage;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.ListAdapter;
import androidx.appcompat.app.a;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class zh1 extends a.C0007a {
    private static final int e = n92.k;
    private static final int f = lb2.a;
    private static final int g = m92.E;
    private Drawable c;
    private final Rect d;

    public zh1(Context context) {
        this(context, 0);
    }

    private static Context x(Context context) {
        int y = y(context);
        Context d = ej1.d(context, null, e, f);
        return y == 0 ? d : new p80(d, y);
    }

    private static int y(Context context) {
        TypedValue a = ai1.a(context, g);
        if (a == null) {
            return 0;
        }
        return a.data;
    }

    private static int z(Context context, int i) {
        return i == 0 ? y(context) : i;
    }

    @Override // androidx.appcompat.app.a.C0007a
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public zh1 c(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
        return (zh1) super.c(listAdapter, onClickListener);
    }

    public zh1 B(boolean z) {
        return (zh1) super.d(z);
    }

    @Override // androidx.appcompat.app.a.C0007a
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public zh1 e(View view) {
        return (zh1) super.e(view);
    }

    @Override // androidx.appcompat.app.a.C0007a
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public zh1 f(Drawable drawable) {
        return (zh1) super.f(drawable);
    }

    public zh1 E(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
        return (zh1) super.g(charSequenceArr, onClickListener);
    }

    public zh1 F(int i) {
        return (zh1) super.h(i);
    }

    public zh1 G(CharSequence charSequence) {
        return (zh1) super.i(charSequence);
    }

    public zh1 H(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        return (zh1) super.j(charSequenceArr, zArr, onMultiChoiceClickListener);
    }

    public zh1 I(int i, DialogInterface.OnClickListener onClickListener) {
        return (zh1) super.k(i, onClickListener);
    }

    public zh1 J(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        return (zh1) super.l(charSequence, onClickListener);
    }

    public zh1 K(int i, DialogInterface.OnClickListener onClickListener) {
        return (zh1) super.m(i, onClickListener);
    }

    @Override // androidx.appcompat.app.a.C0007a
    /* renamed from: L, reason: merged with bridge method [inline-methods] */
    public zh1 n(DialogInterface.OnKeyListener onKeyListener) {
        return (zh1) super.n(onKeyListener);
    }

    public zh1 M(int i, DialogInterface.OnClickListener onClickListener) {
        return (zh1) super.o(i, onClickListener);
    }

    public zh1 N(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        return (zh1) super.p(charSequence, onClickListener);
    }

    public zh1 O(int i, int i2, DialogInterface.OnClickListener onClickListener) {
        return (zh1) super.q(i, i2, onClickListener);
    }

    @Override // androidx.appcompat.app.a.C0007a
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public zh1 r(ListAdapter listAdapter, int i, DialogInterface.OnClickListener onClickListener) {
        return (zh1) super.r(listAdapter, i, onClickListener);
    }

    public zh1 Q(CharSequence[] charSequenceArr, int i, DialogInterface.OnClickListener onClickListener) {
        return (zh1) super.s(charSequenceArr, i, onClickListener);
    }

    public zh1 R(int i) {
        return (zh1) super.t(i);
    }

    @Override // androidx.appcompat.app.a.C0007a
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public zh1 u(CharSequence charSequence) {
        return (zh1) super.u(charSequence);
    }

    public zh1 T(View view) {
        return (zh1) super.v(view);
    }

    @Override // androidx.appcompat.app.a.C0007a
    public a a() {
        a a = super.a();
        Window window = a.getWindow();
        View decorView = window.getDecorView();
        Drawable drawable = this.c;
        if (drawable instanceof yi1) {
            ((yi1) drawable).h0(decorView.getElevation());
        }
        window.setBackgroundDrawable(ti1.b(this.c, this.d));
        decorView.setOnTouchListener(new m51(a, this.d));
        return a;
    }

    public zh1(Context context, int i) {
        super(x(context), z(context, i));
        Context b = b();
        Resources.Theme theme = b.getTheme();
        int i2 = e;
        int i3 = f;
        this.d = ti1.a(b, i2, i3);
        int c = pi1.c(b, m92.p, getClass().getCanonicalName());
        TypedArray obtainStyledAttributes = b.obtainStyledAttributes(null, tb2.i4, i2, i3);
        int color = obtainStyledAttributes.getColor(tb2.n4, c);
        obtainStyledAttributes.recycle();
        yi1 yi1Var = new yi1(b, null, i2, i3);
        yi1Var.W(b);
        yi1Var.i0(ColorStateList.valueOf(color));
        if (Build.VERSION.SDK_INT >= 28) {
            TypedValue typedValue = new TypedValue();
            theme.resolveAttribute(R.attr.dialogCornerRadius, typedValue, true);
            float dimension = typedValue.getDimension(b().getResources().getDisplayMetrics());
            if (typedValue.type == 5 && dimension >= 0.0f) {
                yi1Var.e0(dimension);
            }
        }
        this.c = yi1Var;
    }
}
