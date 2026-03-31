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
import defpackage.ab3;
import defpackage.ai1;
import defpackage.bf3;
import defpackage.by1;
import defpackage.da2;
import defpackage.gb2;
import defpackage.he3;
import defpackage.kj0;
import defpackage.la2;
import defpackage.lb2;
import defpackage.m51;
import defpackage.m92;
import defpackage.n51;
import defpackage.tb2;
import defpackage.vc3;
import defpackage.xy1;
import defpackage.y92;
import defpackage.ya2;
import defpackage.yi1;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class i<S> extends androidx.fragment.app.f {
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
    private yi1 e1;
    private Button f1;
    private boolean g1;
    private CharSequence h1;
    private CharSequence i1;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements by1 {
        final /* synthetic */ int a;
        final /* synthetic */ View b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;

        a(int i, View view, int i2, int i3, int i4) {
            this.a = i;
            this.b = view;
            this.c = i2;
            this.d = i3;
            this.e = i4;
        }

        @Override // defpackage.by1
        public bf3 a(View view, bf3 bf3Var) {
            n51 f = bf3Var.f(bf3.p.e());
            if (this.a >= 0) {
                this.b.getLayoutParams().height = this.a + f.b;
                View view2 = this.b;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.b;
            view3.setPadding(this.c + f.a, this.d + f.b, this.e + f.c, view3.getPaddingBottom());
            return bf3Var;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends xy1 {
        b() {
        }

        @Override // defpackage.xy1
        public void a() {
            i.this.f1.setEnabled(false);
        }

        @Override // defpackage.xy1
        public void b(Object obj) {
            i iVar = i.this;
            iVar.V2(iVar.J2());
            i.this.f1.setEnabled(i.this.G2().V());
        }
    }

    public static /* synthetic */ void B2(i iVar, View view) {
        iVar.f1.setEnabled(iVar.G2().V());
        iVar.d1.toggle();
        iVar.S0 = iVar.S0 == 1 ? 0 : 1;
        iVar.X2(iVar.d1);
        iVar.U2();
    }

    private static Drawable E2(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, a7.b(context, da2.e));
        stateListDrawable.addState(new int[0], a7.b(context, da2.f));
        return stateListDrawable;
    }

    private void F2(Window window) {
        if (this.g1) {
            return;
        }
        View findViewById = S1().findViewById(la2.i);
        kj0.a(window, true, vc3.h(findViewById), null);
        int paddingTop = findViewById.getPaddingTop();
        ab3.t0(findViewById, new a(findViewById.getLayoutParams().height, findViewById, findViewById.getPaddingLeft(), paddingTop, findViewById.getPaddingRight()));
        this.g1 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DateSelector G2() {
        if (this.K0 == null) {
            this.K0 = (DateSelector) L().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.K0;
    }

    private static CharSequence H2(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String[] split = TextUtils.split(String.valueOf(charSequence), "\n");
        return split.length > 1 ? split[0] : charSequence;
    }

    private String I2() {
        return G2().R(R1());
    }

    private static int K2(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(y92.y0);
        int i = Month.g().p;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(y92.A0) * i) + ((i - 1) * resources.getDimensionPixelOffset(y92.E0));
    }

    private int M2(Context context) {
        int i = this.J0;
        return i != 0 ? i : G2().S(context);
    }

    private void N2(Context context) {
        this.d1.setTag(l1);
        this.d1.setImageDrawable(E2(context));
        this.d1.setChecked(this.S0 != 0);
        ab3.j0(this.d1, null);
        X2(this.d1);
        this.d1.setOnClickListener(new View.OnClickListener() { // from class: si1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i.B2(i.this, view);
            }
        });
    }

    static boolean O2(Context context) {
        return T2(context, R.attr.windowFullscreen);
    }

    private boolean P2() {
        return i0().getConfiguration().orientation == 2;
    }

    static boolean Q2(Context context) {
        return T2(context, m92.m0);
    }

    static boolean T2(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(ai1.f(context, m92.J, h.class.getCanonicalName()), new int[]{i});
        boolean z = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z;
    }

    private void U2() {
        int M2 = M2(R1());
        h E2 = h.E2(G2(), M2, this.M0, this.N0);
        this.O0 = E2;
        m mVar = E2;
        if (this.S0 == 1) {
            mVar = j.m2(G2(), M2, this.M0);
        }
        this.L0 = mVar;
        W2();
        V2(J2());
        androidx.fragment.app.q n = M().n();
        n.n(la2.z, this.L0);
        n.i();
        this.L0.k2(new b());
    }

    private void W2() {
        this.b1.setText((this.S0 == 1 && P2()) ? this.i1 : this.h1);
    }

    private void X2(CheckableImageButton checkableImageButton) {
        this.d1.setContentDescription(this.S0 == 1 ? checkableImageButton.getContext().getString(gb2.U) : checkableImageButton.getContext().getString(gb2.W));
    }

    public String J2() {
        return G2().t(N());
    }

    public final Object L2() {
        return G2().d0();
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
        this.i1 = H2(charSequence);
    }

    public void R2(View view) {
        Iterator it = this.G0.iterator();
        while (it.hasNext()) {
            ((View.OnClickListener) it.next()).onClick(view);
        }
        n2();
    }

    @Override // androidx.fragment.app.Fragment
    public final View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(this.R0 ? ya2.D : ya2.C, viewGroup);
        Context context = inflate.getContext();
        DayViewDecorator dayViewDecorator = this.N0;
        if (dayViewDecorator != null) {
            dayViewDecorator.h(context);
        }
        if (this.R0) {
            inflate.findViewById(la2.z).setLayoutParams(new LinearLayout.LayoutParams(K2(context), -2));
        } else {
            inflate.findViewById(la2.A).setLayoutParams(new LinearLayout.LayoutParams(K2(context), -1));
        }
        TextView textView = (TextView) inflate.findViewById(la2.G);
        this.c1 = textView;
        textView.setAccessibilityLiveRegion(1);
        this.d1 = (CheckableImageButton) inflate.findViewById(la2.H);
        this.b1 = (TextView) inflate.findViewById(la2.L);
        N2(context);
        this.f1 = (Button) inflate.findViewById(la2.d);
        if (G2().V()) {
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
        this.f1.setOnClickListener(new View.OnClickListener() { // from class: qi1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i.this.S2(view);
            }
        });
        Button button = (Button) inflate.findViewById(la2.a);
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
        button.setOnClickListener(new View.OnClickListener() { // from class: ri1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i.this.R2(view);
            }
        });
        return inflate;
    }

    public void S2(View view) {
        Iterator it = this.F0.iterator();
        if (!it.hasNext()) {
            n2();
        } else {
            he3.a(it.next());
            L2();
            throw null;
        }
    }

    void V2(String str) {
        this.c1.setContentDescription(I2());
        this.c1.setText(str);
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public final void k1(Bundle bundle) {
        super.k1(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.J0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.K0);
        CalendarConstraints.b bVar = new CalendarConstraints.b(this.M0);
        h hVar = this.O0;
        Month z2 = hVar == null ? null : hVar.z2();
        if (z2 != null) {
            bVar.b(z2.r);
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
            F2(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = i0().getDimensionPixelOffset(y92.C0);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.e1, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new m51(w2(), rect));
        }
        U2();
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
        Dialog dialog = new Dialog(R1(), M2(R1()));
        Context context = dialog.getContext();
        this.R0 = O2(context);
        int i = m92.J;
        int i2 = lb2.O;
        this.e1 = new yi1(context, null, i, i2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, tb2.h5, i, i2);
        int color = obtainStyledAttributes.getColor(tb2.i5, 0);
        obtainStyledAttributes.recycle();
        this.e1.W(context);
        this.e1.i0(ColorStateList.valueOf(color));
        this.e1.h0(dialog.getWindow().getDecorView().getElevation());
        return dialog;
    }
}
