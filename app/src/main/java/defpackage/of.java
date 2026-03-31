package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.metaquotes.channels.q;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class of extends q {
    private ImageView e;
    private ImageView f;
    private ImageView g;
    private ImageView h;
    private TextView i;
    private TextView j;
    private RelativeLayout k;
    private ConstraintLayout l;
    private EditText m;
    private ImageView n;
    private TextView o;
    private a p;
    private e21 q;
    private e21 r;
    private p11 s;
    private p11 t;
    private p11 u;
    private boolean v;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public enum a {
        MAIN_PAGE,
        CHAT_PAGE,
        INNER_PAGE,
        HIDDEN
    }

    public of(Activity activity, Context context, View view) {
        this(activity, context, view, ma2.i4);
    }

    private void A() {
        ar1 v = cs1.c(this.c).v();
        if (v != null) {
            if (v.r() == ma2.D2) {
                this.p = a.MAIN_PAGE;
            } else if (v.r() == ma2.H2) {
                this.p = a.CHAT_PAGE;
            } else {
                this.p = a.INNER_PAGE;
            }
        }
    }

    private void B(int i) {
        this.d = this.b.findViewById(i);
    }

    private void C() {
        this.e = (ImageView) b(ma2.B1);
        this.f = (ImageView) b(ma2.z1);
        this.g = (ImageView) b(ma2.D1);
        this.i = (TextView) b(ma2.Y3);
        this.h = (ImageView) b(ma2.Z2);
        this.j = (TextView) b(ma2.F0);
        this.l = (ConstraintLayout) b(ma2.Q);
        this.k = (RelativeLayout) b(ma2.y3);
        this.m = (EditText) b(ma2.Q0);
        this.n = (ImageView) b(ma2.E1);
        this.o = (TextView) b(ma2.e4);
        this.e.setOnClickListener(new View.OnClickListener() { // from class: hf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                of.this.D(view);
            }
        });
        this.g.setOnClickListener(new View.OnClickListener() { // from class: jf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                of.this.E(view);
            }
        });
        this.l.setOnClickListener(new View.OnClickListener() { // from class: kf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                of.this.F(view);
            }
        });
        this.n.setOnClickListener(new View.OnClickListener() { // from class: lf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                of.this.G(view);
            }
        });
        J();
        this.m.addTextChangedListener(new b21() { // from class: mf
            @Override // android.text.TextWatcher
            public /* synthetic */ void afterTextChanged(Editable editable) {
                a21.a(this, editable);
            }

            @Override // android.text.TextWatcher
            public /* synthetic */ void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                a21.b(this, charSequence, i, i2, i3);
            }

            @Override // android.text.TextWatcher
            public /* synthetic */ void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                a21.c(this, charSequence, i, i2, i3);
            }

            @Override // defpackage.b21
            public final void q(String str) {
                of.this.H(str);
            }
        });
        this.m.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: nf
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                of.this.I(view, z);
            }
        });
        V(this.p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(View view) {
        p11 p11Var = this.s;
        if (p11Var != null) {
            p11Var.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(View view) {
        p11 p11Var = this.t;
        if (p11Var != null) {
            p11Var.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(View view) {
        p11 p11Var = this.u;
        if (p11Var != null) {
            p11Var.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(View view) {
        J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(String str) {
        e21 e21Var = this.r;
        if (e21Var != null) {
            e21Var.a(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(View view, boolean z) {
        boolean z2 = this.v;
        this.v = !z2;
        this.n.setImageResource(!z2 ? ea2.n : ea2.L);
        if (!this.v) {
            sc3.c(this.b.getWindow(), this.c);
        }
        e21 e21Var = this.q;
        if (e21Var != null) {
            e21Var.a(Boolean.valueOf(this.v));
        }
    }

    private void J() {
        this.m.getText().clear();
        this.m.clearFocus();
    }

    private void z(int i) {
        B(i);
        A();
        C();
    }

    public of K(Drawable drawable) {
        return N(this.f, drawable);
    }

    public of L(p11 p11Var) {
        this.u = p11Var;
        return this;
    }

    public of M(ImageView imageView, int i) {
        imageView.setImageResource(i);
        imageView.setVisibility(0);
        return this;
    }

    public of N(ImageView imageView, Drawable drawable) {
        imageView.setImageDrawable(drawable);
        imageView.setVisibility(0);
        return this;
    }

    public of O(int i) {
        return M(this.e, i);
    }

    public of P(Drawable drawable) {
        return N(this.e, drawable);
    }

    public of Q(p11 p11Var) {
        this.s = p11Var;
        return this;
    }

    public of R(int i) {
        return M(this.g, i);
    }

    public of S(p11 p11Var) {
        this.t = p11Var;
        return this;
    }

    public of T(e21 e21Var) {
        this.q = e21Var;
        return this;
    }

    public of U(e21 e21Var) {
        this.r = e21Var;
        return this;
    }

    public of V(a aVar) {
        if (aVar == a.MAIN_PAGE) {
            i(this.o, this.l);
            r(this.e, this.k, this.g);
            O(ea2.j);
            R(ea2.h);
        } else if (aVar == a.CHAT_PAGE) {
            i(this.o, this.k);
            r(this.e, this.l, this.g);
            O(ea2.j);
            R(ea2.L);
            h(this.g);
        } else if (aVar == a.INNER_PAGE) {
            i(this.l, this.k, this.e, this.g);
            o(this.o);
        } else if (aVar == a.HIDDEN) {
            i(this.l, this.k, this.e, this.g, this.o);
        }
        Z(null);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
        marginLayoutParams.rightMargin = aVar == a.INNER_PAGE ? d(z92.i) : 0;
        this.e.setLayoutParams(marginLayoutParams);
        return this;
    }

    public of W(String str) {
        this.j.setText(str);
        if (TextUtils.isEmpty(str)) {
            i(this.j, this.h);
            return this;
        }
        r(this.j, this.h);
        return this;
    }

    public of X(int i) {
        this.o.setText(i);
        this.i.setText(i);
        return this;
    }

    public of Y(String str) {
        this.o.setText(str);
        this.i.setText(str);
        return this;
    }

    public of Z(Integer num) {
        w03.a(this.i, num);
        return this;
    }

    @Override // net.metaquotes.channels.q
    protected int c() {
        return ma2.i4;
    }

    public of y() {
        this.e.setVisibility(8);
        return this;
    }

    public of(Activity activity, Context context, View view, int i) {
        super(activity, context, view);
        this.p = a.MAIN_PAGE;
        z(i);
    }
}
