package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.i;
import com.google.android.material.internal.CheckableImageButton;
import defpackage.a7;
import defpackage.aq1;
import defpackage.az2;
import defpackage.b11;
import defpackage.b12;
import defpackage.b22;
import defpackage.c02;
import defpackage.g03;
import defpackage.ix2;
import defpackage.j22;
import defpackage.nd1;
import defpackage.o02;
import defpackage.o12;
import defpackage.t02;
import defpackage.tc1;
import defpackage.w12;
import defpackage.wq1;
import defpackage.xg0;
import defpackage.z03;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class i<S> extends androidx.fragment.app.f {
    static final Object j1 = "CONFIRM_BUTTON_TAG";
    static final Object k1 = "CANCEL_BUTTON_TAG";
    static final Object l1 = "TOGGLE_BUTTON_TAG";
    private final LinkedHashSet F0 = new LinkedHashSet();
    private final LinkedHashSet G0 = new LinkedHashSet();
    private final LinkedHashSet H0 = new LinkedHashSet();
    private final LinkedHashSet I0 = new LinkedHashSet();
    private int J0;
    private DateSelector K0;
    private m L0;
    private CalendarConstraints M0;
    private DayViewDecorator N0;
    private h O0;
    private int P0;
    private CharSequence Q0;
    private boolean R0;
    private int S0;
    private int T0;
    private CharSequence U0;
    private int V0;
    private CharSequence W0;
    private int X0;
    private CharSequence Y0;
    private int Z0;
    private CharSequence a1;
    private TextView b1;
    private TextView c1;
    private CheckableImageButton d1;
    private nd1 e1;
    private Button f1;
    private boolean g1;
    private CharSequence h1;
    private CharSequence i1;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = i.this.F0.iterator();
            if (!it.hasNext()) {
                i.this.n2();
            } else {
                g03.a(it.next());
                i.this.O2();
                throw null;
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = i.this.G0.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            i.this.n2();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements aq1 {
        final /* synthetic */ int a;
        final /* synthetic */ View b;
        final /* synthetic */ int c;

        c(int i, View view, int i2) {
            this.a = i;
            this.b = view;
            this.c = i2;
        }

        @Override // defpackage.aq1
        public z03 a(View view, z03 z03Var) {
            int i = z03Var.f(z03.m.d()).b;
            if (this.a >= 0) {
                this.b.getLayoutParams().height = this.a + i;
                View view2 = this.b;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.b;
            view3.setPadding(view3.getPaddingLeft(), this.c + i, this.b.getPaddingRight(), this.b.getPaddingBottom());
            return z03Var;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class d extends wq1 {
        d() {
        }

        @Override // defpackage.wq1
        public void a() {
            i.this.f1.setEnabled(false);
        }

        @Override // defpackage.wq1
        public void b(Object obj) {
            i iVar = i.this;
            iVar.W2(iVar.M2());
            i.this.f1.setEnabled(i.this.J2().P());
        }
    }

    public static /* synthetic */ void C2(i iVar, View view) {
        iVar.f1.setEnabled(iVar.J2().P());
        iVar.d1.toggle();
        iVar.S0 = iVar.S0 == 1 ? 0 : 1;
        iVar.Y2(iVar.d1);
        iVar.V2();
    }

    private static Drawable H2(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, a7.b(context, t02.e));
        stateListDrawable.addState(new int[0], a7.b(context, t02.f));
        return stateListDrawable;
    }

    private void I2(Window window) {
        if (this.g1) {
            return;
        }
        View findViewById = S1().findViewById(b12.i);
        xg0.a(window, true, az2.h(findViewById), null);
        ix2.E0(findViewById, new c(findViewById.getLayoutParams().height, findViewById, findViewById.getPaddingTop()));
        this.g1 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DateSelector J2() {
        if (this.K0 == null) {
            this.K0 = (DateSelector) L().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.K0;
    }

    private static CharSequence K2(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String[] split = TextUtils.split(String.valueOf(charSequence), "\n");
        return split.length > 1 ? split[0] : charSequence;
    }

    private String L2() {
        return J2().I(R1());
    }

    private static int N2(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(o02.q0);
        int i = Month.e().p;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(o02.s0) * i) + ((i - 1) * resources.getDimensionPixelOffset(o02.w0));
    }

    private int P2(Context context) {
        int i = this.J0;
        return i != 0 ? i : J2().L(context);
    }

    private void Q2(Context context) {
        this.d1.setTag(l1);
        this.d1.setImageDrawable(H2(context));
        this.d1.setChecked(this.S0 != 0);
        ix2.q0(this.d1, null);
        Y2(this.d1);
        this.d1.setOnClickListener(new View.OnClickListener() { // from class: hd1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i.C2(i.this, view);
            }
        });
    }

    static boolean R2(Context context) {
        return U2(context, R.attr.windowFullscreen);
    }

    private boolean S2() {
        return i0().getConfiguration().orientation == 2;
    }

    static boolean T2(Context context) {
        return U2(context, c02.m0);
    }

    static boolean U2(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(tc1.d(context, c02.M, h.class.getCanonicalName()), new int[]{i});
        boolean z = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z;
    }

    private void V2() {
        int P2 = P2(R1());
        h C2 = h.C2(J2(), P2, this.M0, this.N0);
        this.O0 = C2;
        m mVar = C2;
        if (this.S0 == 1) {
            mVar = j.m2(J2(), P2, this.M0);
        }
        this.L0 = mVar;
        X2();
        W2(M2());
        androidx.fragment.app.q n = M().n();
        n.n(b12.A, this.L0);
        n.i();
        this.L0.k2(new d());
    }

    private void X2() {
        this.b1.setText((this.S0 == 1 && S2()) ? this.i1 : this.h1);
    }

    private void Y2(CheckableImageButton checkableImageButton) {
        this.d1.setContentDescription(this.S0 == 1 ? checkableImageButton.getContext().getString(w12.T) : checkableImageButton.getContext().getString(w12.V));
    }

    public String M2() {
        return J2().d(N());
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public final void O0(Bundle bundle) {
        super.O0(bundle);
        if (bundle == null) {
            bundle = L();
        }
        this.J0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.K0 = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.M0 = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.N0 = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.P0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.Q0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.S0 = bundle.getInt("INPUT_MODE_KEY");
        this.T0 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.U0 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.V0 = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.W0 = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.X0 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.Y0 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.Z0 = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.a1 = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence charSequence = this.Q0;
        if (charSequence == null) {
            charSequence = R1().getResources().getText(this.P0);
        }
        this.h1 = charSequence;
        this.i1 = K2(charSequence);
    }

    public final Object O2() {
        return J2().X();
    }

    @Override // androidx.fragment.app.Fragment
    public final View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(this.R0 ? o12.B : o12.A, viewGroup);
        Context context = inflate.getContext();
        DayViewDecorator dayViewDecorator = this.N0;
        if (dayViewDecorator != null) {
            dayViewDecorator.i(context);
        }
        if (this.R0) {
            inflate.findViewById(b12.A).setLayoutParams(new LinearLayout.LayoutParams(N2(context), -2));
        } else {
            inflate.findViewById(b12.B).setLayoutParams(new LinearLayout.LayoutParams(N2(context), -1));
        }
        TextView textView = (TextView) inflate.findViewById(b12.H);
        this.c1 = textView;
        ix2.s0(textView, 1);
        this.d1 = (CheckableImageButton) inflate.findViewById(b12.I);
        this.b1 = (TextView) inflate.findViewById(b12.M);
        Q2(context);
        this.f1 = (Button) inflate.findViewById(b12.d);
        if (J2().P()) {
            this.f1.setEnabled(true);
        } else {
            this.f1.setEnabled(false);
        }
        this.f1.setTag(j1);
        CharSequence charSequence = this.U0;
        if (charSequence != null) {
            this.f1.setText(charSequence);
        } else {
            int i = this.T0;
            if (i != 0) {
                this.f1.setText(i);
            }
        }
        CharSequence charSequence2 = this.W0;
        if (charSequence2 != null) {
            this.f1.setContentDescription(charSequence2);
        } else if (this.V0 != 0) {
            this.f1.setContentDescription(N().getResources().getText(this.V0));
        }
        this.f1.setOnClickListener(new a());
        Button button = (Button) inflate.findViewById(b12.a);
        button.setTag(k1);
        CharSequence charSequence3 = this.Y0;
        if (charSequence3 != null) {
            button.setText(charSequence3);
        } else {
            int i2 = this.X0;
            if (i2 != 0) {
                button.setText(i2);
            }
        }
        CharSequence charSequence4 = this.a1;
        if (charSequence4 != null) {
            button.setContentDescription(charSequence4);
        } else if (this.Z0 != 0) {
            button.setContentDescription(N().getResources().getText(this.Z0));
        }
        button.setOnClickListener(new b());
        return inflate;
    }

    void W2(String str) {
        this.c1.setContentDescription(L2());
        this.c1.setText(str);
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public final void k1(Bundle bundle) {
        super.k1(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.J0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.K0);
        CalendarConstraints.b bVar = new CalendarConstraints.b(this.M0);
        h hVar = this.O0;
        Month x2 = hVar == null ? null : hVar.x2();
        if (x2 != null) {
            bVar.b(x2.r);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar.a());
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.N0);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.P0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.Q0);
        bundle.putInt("INPUT_MODE_KEY", this.S0);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.T0);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.U0);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.V0);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.W0);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.X0);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.Y0);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.Z0);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.a1);
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        Window window = w2().getWindow();
        if (this.R0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.e1);
            I2(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = i0().getDimensionPixelOffset(o02.u0);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.e1, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new b11(w2(), rect));
        }
        V2();
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void m1() {
        this.L0.l2();
        super.m1();
    }

    @Override // androidx.fragment.app.f, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.H0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.f, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.I0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) s0();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.f
    public final Dialog s2(Bundle bundle) {
        Dialog dialog = new Dialog(R1(), P2(R1()));
        Context context = dialog.getContext();
        this.R0 = R2(context);
        int i = c02.M;
        int i2 = b22.L;
        this.e1 = new nd1(context, null, i, i2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, j22.k5, i, i2);
        int color = obtainStyledAttributes.getColor(j22.l5, 0);
        obtainStyledAttributes.recycle();
        this.e1.Q(context);
        this.e1.b0(ColorStateList.valueOf(color));
        this.e1.a0(ix2.w(dialog.getWindow().getDecorView()));
        return dialog;
    }
}
