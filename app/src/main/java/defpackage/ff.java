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

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ff extends q {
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
    private sx0 q;
    private sx0 r;
    private dx0 s;
    private dx0 t;
    private dx0 u;
    private boolean v;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public enum a {
        MAIN_PAGE,
        CHAT_PAGE,
        INNER_PAGE,
        HIDDEN
    }

    public ff(Activity activity, Context context, View view) {
        this(activity, context, view, c12.o4);
    }

    private void A() {
        sk1 v = ul1.c(this.c).v();
        if (v != null) {
            if (v.s() == c12.I2) {
                this.p = a.MAIN_PAGE;
            } else if (v.s() == c12.M2) {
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
        this.e = (ImageView) b(c12.G1);
        this.f = (ImageView) b(c12.E1);
        this.g = (ImageView) b(c12.I1);
        this.i = (TextView) b(c12.e4);
        this.h = (ImageView) b(c12.e3);
        this.j = (TextView) b(c12.I0);
        this.l = (ConstraintLayout) b(c12.T);
        this.k = (RelativeLayout) b(c12.E3);
        this.m = (EditText) b(c12.V0);
        this.n = (ImageView) b(c12.J1);
        this.o = (TextView) b(c12.k4);
        this.e.setOnClickListener(new View.OnClickListener() { // from class: ze
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ff.this.D(view);
            }
        });
        this.g.setOnClickListener(new View.OnClickListener() { // from class: af
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ff.this.E(view);
            }
        });
        this.l.setOnClickListener(new View.OnClickListener() { // from class: bf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ff.this.F(view);
            }
        });
        this.n.setOnClickListener(new View.OnClickListener() { // from class: cf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ff.this.G(view);
            }
        });
        J();
        this.m.addTextChangedListener(new px0() { // from class: df
            @Override // android.text.TextWatcher
            public /* synthetic */ void afterTextChanged(Editable editable) {
                ox0.a(this, editable);
            }

            @Override // android.text.TextWatcher
            public /* synthetic */ void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                ox0.b(this, charSequence, i, i2, i3);
            }

            @Override // android.text.TextWatcher
            public /* synthetic */ void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                ox0.c(this, charSequence, i, i2, i3);
            }

            @Override // defpackage.px0
            public final void q(String str) {
                ff.this.H(str);
            }
        });
        this.m.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ef
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                ff.this.I(view, z);
            }
        });
        V(this.p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(View view) {
        dx0 dx0Var = this.s;
        if (dx0Var != null) {
            dx0Var.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(View view) {
        dx0 dx0Var = this.t;
        if (dx0Var != null) {
            dx0Var.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(View view) {
        dx0 dx0Var = this.u;
        if (dx0Var != null) {
            dx0Var.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(View view) {
        J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(String str) {
        sx0 sx0Var = this.r;
        if (sx0Var != null) {
            sx0Var.a(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(View view, boolean z) {
        boolean z2 = this.v;
        this.v = !z2;
        this.n.setImageResource(!z2 ? u02.n : u02.M);
        if (!this.v) {
            xy2.c(this.b.getWindow(), this.c);
        }
        sx0 sx0Var = this.q;
        if (sx0Var != null) {
            sx0Var.a(Boolean.valueOf(this.v));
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

    public ff K(Drawable drawable) {
        return N(this.f, drawable);
    }

    public ff L(dx0 dx0Var) {
        this.u = dx0Var;
        return this;
    }

    public ff M(ImageView imageView, int i) {
        imageView.setImageResource(i);
        imageView.setVisibility(0);
        return this;
    }

    public ff N(ImageView imageView, Drawable drawable) {
        imageView.setImageDrawable(drawable);
        imageView.setVisibility(0);
        return this;
    }

    public ff O(int i) {
        return M(this.e, i);
    }

    public ff P(Drawable drawable) {
        return N(this.e, drawable);
    }

    public ff Q(dx0 dx0Var) {
        this.s = dx0Var;
        return this;
    }

    public ff R(int i) {
        return M(this.g, i);
    }

    public ff S(dx0 dx0Var) {
        this.t = dx0Var;
        return this;
    }

    public ff T(sx0 sx0Var) {
        this.q = sx0Var;
        return this;
    }

    public ff U(sx0 sx0Var) {
        this.r = sx0Var;
        return this;
    }

    public ff V(a aVar) {
        if (aVar == a.MAIN_PAGE) {
            i(this.o, this.l);
            r(this.e, this.k, this.g);
            O(u02.j);
            R(u02.h);
        } else if (aVar == a.CHAT_PAGE) {
            i(this.o, this.k);
            r(this.e, this.l, this.g);
            O(u02.j);
            R(u02.M);
            h(this.g);
        } else if (aVar == a.INNER_PAGE) {
            i(this.l, this.k, this.e, this.g);
            o(this.o);
        } else if (aVar == a.HIDDEN) {
            i(this.l, this.k, this.e, this.g, this.o);
        }
        Z(null);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
        marginLayoutParams.rightMargin = aVar == a.INNER_PAGE ? d(p02.i) : 0;
        this.e.setLayoutParams(marginLayoutParams);
        return this;
    }

    public ff W(String str) {
        this.j.setText(str);
        if (TextUtils.isEmpty(str)) {
            i(this.j, this.h);
            return this;
        }
        r(this.j, this.h);
        return this;
    }

    public ff X(int i) {
        this.o.setText(i);
        this.i.setText(i);
        return this;
    }

    public ff Y(String str) {
        this.o.setText(str);
        this.i.setText(str);
        return this;
    }

    public ff Z(Integer num) {
        uo2.a(this.i, num);
        return this;
    }

    @Override // net.metaquotes.channels.q
    protected int c() {
        return c12.o4;
    }

    public ff y() {
        this.e.setVisibility(8);
        return this;
    }

    public ff(Activity activity, Context context, View view, int i) {
        super(activity, context, view);
        this.p = a.MAIN_PAGE;
        z(i);
    }
}
