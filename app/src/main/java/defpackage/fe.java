package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.radiobutton.MaterialRadioButton;
import defpackage.fe;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import net.metaquotes.channels.a1;
import net.metaquotes.channels.q;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class fe extends q {
    private final a1 e;
    private qi0 f;
    private a g;
    private RecyclerView h;
    private RelativeLayout i;
    private EditText j;
    private ImageView k;
    private View l;
    private View m;
    private final Runnable n;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends m21 {

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: fe$a$a, reason: collision with other inner class name */
        public class C0096a extends RecyclerView.d0 {
            private AppCompatTextView u;
            private ImageView v;
            private MaterialRadioButton w;

            public C0096a(View view) {
                super(view);
                this.u = (AppCompatTextView) view.findViewById(c12.F2);
                this.v = (ImageView) view.findViewById(c12.D1);
                this.w = (MaterialRadioButton) view.findViewById(c12.l3);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void Q(qi0 qi0Var, View view) {
                this.w.setChecked(true);
                if (fe.this.f != null) {
                    a aVar = a.this;
                    aVar.X(fe.this.f);
                }
                a.this.a0(qi0Var);
            }

            public void P(final qi0 qi0Var) {
                boolean z = false;
                this.u.setText(String.format(Locale.getDefault(), "%s (%s)", qi0Var.name, qi0Var.login));
                nm.c(qi0Var).c(this.v).e();
                MaterialRadioButton materialRadioButton = this.w;
                if (fe.this.f != null && fe.this.f.id == qi0Var.id) {
                    z = true;
                }
                materialRadioButton.setChecked(z);
                this.a.setOnClickListener(new View.OnClickListener() { // from class: ee
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        fe.a.C0096a.this.Q(qi0Var, view);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void X(qi0 qi0Var) {
            for (int i = 0; i < a(); i++) {
                qi0 qi0Var2 = (qi0) M(i);
                if (qi0Var2 != null && qi0Var2.id == qi0Var.id) {
                    o(i);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a0(qi0 qi0Var) {
            fe.this.f = qi0Var;
            fe.this.J();
        }

        @Override // defpackage.m21
        protected int O(int i) {
            return p12.C;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.m21
        /* renamed from: V, reason: merged with bridge method [inline-methods] */
        public boolean I(qi0 qi0Var, qi0 qi0Var2) {
            return Objects.equals(qi0Var, qi0Var2);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.m21
        /* renamed from: W, reason: merged with bridge method [inline-methods] */
        public boolean J(qi0 qi0Var, qi0 qi0Var2) {
            return qi0Var.id == qi0Var2.id;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.m21
        /* renamed from: Y, reason: merged with bridge method [inline-methods] */
        public void P(C0096a c0096a, qi0 qi0Var) {
            c0096a.P(qi0Var);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.m21
        /* renamed from: Z, reason: merged with bridge method [inline-methods] */
        public C0096a R(View view, int i) {
            return new C0096a(view);
        }

        private a() {
        }
    }

    public fe(Context context, View view, a1 a1Var) {
        super(context, view);
        this.n = new Runnable() { // from class: ae
            @Override // java.lang.Runnable
            public final void run() {
                fe.this.I();
            }
        };
        this.e = a1Var;
        z();
    }

    private void A() {
        RecyclerView recyclerView = (RecyclerView) b(c12.o3);
        this.h = recyclerView;
        recyclerView.setItemAnimator(null);
        a aVar = new a();
        this.g = aVar;
        this.h.setAdapter(aVar);
    }

    private void B() {
        this.j = (EditText) b(c12.V0);
        this.k = (ImageView) b(c12.J1);
        this.m = b(c12.c2);
        this.l = b(c12.b2);
        A();
        this.k.setOnClickListener(new View.OnClickListener() { // from class: be
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                fe.this.C(view);
            }
        });
        this.j.addTextChangedListener(new px0() { // from class: ce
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
                fe.this.D(str);
            }
        });
        RelativeLayout relativeLayout = (RelativeLayout) b(c12.H);
        this.i = relativeLayout;
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: de
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                fe.this.E(view);
            }
        });
        h(this.i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(View view) {
        F();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(String str) {
        this.g.K();
        p(this.m, str.length() >= 3);
        this.k.setImageResource(!TextUtils.isEmpty(str) ? u02.n : u02.M);
        J();
        this.j.removeCallbacks(this.n);
        this.j.postDelayed(this.n, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(View view) {
        G();
    }

    private void F() {
        this.j.getText().clear();
        this.j.clearFocus();
    }

    private void G() {
        h(this.i);
        o(this.l);
        this.e.u(this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        this.j.removeCallbacks(this.n);
        String obj = this.j.getText().toString();
        if (obj.length() >= 3) {
            this.e.J(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        p(this.i, this.f != null);
    }

    private void z() {
        B();
    }

    public void H(List list) {
        this.f = null;
        this.g.S(list);
        h(this.m);
        J();
        this.h.m1(0);
    }

    @Override // net.metaquotes.channels.q
    protected int c() {
        return c12.Z;
    }
}
