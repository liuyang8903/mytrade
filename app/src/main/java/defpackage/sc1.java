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

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class sc1 extends a.C0006a {
    private static final int e = c02.a;
    private static final int f = b22.b;
    private static final int g = c02.I;
    private Drawable c;
    private final Rect d;

    public sc1(Context context, int i) {
        super(r(context), t(context, i));
        Context b = b();
        Resources.Theme theme = b.getTheme();
        int i2 = e;
        int i3 = f;
        this.d = id1.a(b, i2, i3);
        int c = gd1.c(b, c02.w, getClass().getCanonicalName());
        TypedArray obtainStyledAttributes = b.obtainStyledAttributes(null, j22.v4, i2, i3);
        int color = obtainStyledAttributes.getColor(j22.A4, c);
        obtainStyledAttributes.recycle();
        nd1 nd1Var = new nd1(b, null, i2, i3);
        nd1Var.Q(b);
        nd1Var.b0(ColorStateList.valueOf(color));
        if (Build.VERSION.SDK_INT >= 28) {
            TypedValue typedValue = new TypedValue();
            theme.resolveAttribute(R.attr.dialogCornerRadius, typedValue, true);
            float dimension = typedValue.getDimension(b().getResources().getDisplayMetrics());
            if (typedValue.type == 5 && dimension >= 0.0f) {
                nd1Var.Y(dimension);
            }
        }
        this.c = nd1Var;
    }

    private static Context r(Context context) {
        int s = s(context);
        Context c = qd1.c(context, null, e, f);
        return s == 0 ? c : new k70(c, s);
    }

    private static int s(Context context) {
        TypedValue a = tc1.a(context, g);
        if (a == null) {
            return 0;
        }
        return a.data;
    }

    private static int t(Context context, int i) {
        return i == 0 ? s(context) : i;
    }

    public sc1 A(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        return (sc1) super.i(charSequence, onClickListener);
    }

    public sc1 B(int i, DialogInterface.OnClickListener onClickListener) {
        return (sc1) super.j(i, onClickListener);
    }

    @Override // androidx.appcompat.app.a.C0006a
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public sc1 k(DialogInterface.OnKeyListener onKeyListener) {
        return (sc1) super.k(onKeyListener);
    }

    @Override // androidx.appcompat.app.a.C0006a
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public sc1 l(int i, DialogInterface.OnClickListener onClickListener) {
        return (sc1) super.l(i, onClickListener);
    }

    public sc1 E(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        return (sc1) super.m(charSequence, onClickListener);
    }

    @Override // androidx.appcompat.app.a.C0006a
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public sc1 n(ListAdapter listAdapter, int i, DialogInterface.OnClickListener onClickListener) {
        return (sc1) super.n(listAdapter, i, onClickListener);
    }

    @Override // androidx.appcompat.app.a.C0006a
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public sc1 o(int i) {
        return (sc1) super.o(i);
    }

    @Override // androidx.appcompat.app.a.C0006a
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public sc1 p(CharSequence charSequence) {
        return (sc1) super.p(charSequence);
    }

    @Override // androidx.appcompat.app.a.C0006a
    public a a() {
        a a = super.a();
        Window window = a.getWindow();
        View decorView = window.getDecorView();
        Drawable drawable = this.c;
        if (drawable instanceof nd1) {
            ((nd1) drawable).a0(ix2.w(decorView));
        }
        window.setBackgroundDrawable(id1.b(this.c, this.d));
        decorView.setOnTouchListener(new b11(a, this.d));
        return a;
    }

    @Override // androidx.appcompat.app.a.C0006a
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public sc1 c(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
        return (sc1) super.c(listAdapter, onClickListener);
    }

    @Override // androidx.appcompat.app.a.C0006a
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public sc1 d(View view) {
        return (sc1) super.d(view);
    }

    @Override // androidx.appcompat.app.a.C0006a
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public sc1 e(Drawable drawable) {
        return (sc1) super.e(drawable);
    }

    @Override // androidx.appcompat.app.a.C0006a
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public sc1 f(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
        return (sc1) super.f(charSequenceArr, onClickListener);
    }

    @Override // androidx.appcompat.app.a.C0006a
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public sc1 g(CharSequence charSequence) {
        return (sc1) super.g(charSequence);
    }

    @Override // androidx.appcompat.app.a.C0006a
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public sc1 h(int i, DialogInterface.OnClickListener onClickListener) {
        return (sc1) super.h(i, onClickListener);
    }
}
