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
import defpackage.ne;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import net.metaquotes.channels.a1;
import net.metaquotes.channels.q;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ne extends q {
    private final a1 e;
    private dl0 f;
    private a g;
    private RecyclerView h;
    private RelativeLayout i;
    private EditText j;
    private ImageView k;
    private View l;
    private View m;
    private final Runnable n;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends c71 {

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: ne$a$a, reason: collision with other inner class name */
        public class C0111a extends RecyclerView.d0 {
            private AppCompatTextView u;
            private ImageView v;
            private MaterialRadioButton w;

            public C0111a(View view) {
                super(view);
                this.u = (AppCompatTextView) view.findViewById(ma2.A2);
                this.v = (ImageView) view.findViewById(ma2.y1);
                this.w = (MaterialRadioButton) view.findViewById(ma2.g3);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void Q(dl0 dl0Var, View view) {
                this.w.setChecked(true);
                if (ne.this.f != null) {
                    a aVar = a.this;
                    aVar.X(ne.this.f);
                }
                a.this.a0(dl0Var);
            }

            public void P(final dl0 dl0Var) {
                boolean z = false;
                this.u.setText(String.format(Locale.getDefault(), "%s (%s)", dl0Var.name, dl0Var.login));
                fn.c(dl0Var).c(this.v).e();
                MaterialRadioButton materialRadioButton = this.w;
                if (ne.this.f != null && ne.this.f.id == dl0Var.id) {
                    z = true;
                }
                materialRadioButton.setChecked(z);
                this.a.setOnClickListener(new View.OnClickListener() { // from class: me
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ne.a.C0111a.this.Q(dl0Var, view);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void X(dl0 dl0Var) {
            for (int i = 0; i < a(); i++) {
                dl0 dl0Var2 = (dl0) M(i);
                if (dl0Var2 != null && dl0Var2.id == dl0Var.id) {
                    o(i);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a0(dl0 dl0Var) {
            ne.this.f = dl0Var;
            ne.this.J();
        }

        @Override // defpackage.c71
        protected int O(int i) {
            return za2.B;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.c71
        /* renamed from: V, reason: merged with bridge method [inline-methods] */
        public boolean I(dl0 dl0Var, dl0 dl0Var2) {
            return Objects.equals(dl0Var, dl0Var2);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.c71
        /* renamed from: W, reason: merged with bridge method [inline-methods] */
        public boolean J(dl0 dl0Var, dl0 dl0Var2) {
            return dl0Var.id == dl0Var2.id;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.c71
        /* renamed from: Y, reason: merged with bridge method [inline-methods] */
        public void P(C0111a c0111a, dl0 dl0Var) {
            c0111a.P(dl0Var);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.c71
        /* renamed from: Z, reason: merged with bridge method [inline-methods] */
        public C0111a R(View view, int i) {
            return new C0111a(view);
        }

        private a() {
        }
    }

    public ne(Context context, View view, a1 a1Var) {
        super(context, view);
        this.n = new Runnable() { // from class: ie
            @Override // java.lang.Runnable
            public final void run() {
                ne.this.I();
            }
        };
        this.e = a1Var;
        z();
    }

    private void A() {
        RecyclerView recyclerView = (RecyclerView) b(ma2.j3);
        this.h = recyclerView;
        recyclerView.setItemAnimator(null);
        a aVar = new a();
        this.g = aVar;
        this.h.setAdapter(aVar);
    }

    private void B() {
        this.j = (EditText) b(ma2.Q0);
        this.k = (ImageView) b(ma2.E1);
        this.m = b(ma2.X1);
        this.l = b(ma2.W1);
        A();
        this.k.setOnClickListener(new View.OnClickListener() { // from class: je
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ne.this.C(view);
            }
        });
        this.j.addTextChangedListener(new b21() { // from class: ke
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
                ne.this.D(str);
            }
        });
        RelativeLayout relativeLayout = (RelativeLayout) b(ma2.F);
        this.i = relativeLayout;
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: le
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ne.this.E(view);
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
        this.k.setImageResource(!TextUtils.isEmpty(str) ? ea2.n : ea2.L);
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
        this.e.n(this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        this.j.removeCallbacks(this.n);
        String obj = this.j.getText().toString();
        if (obj.length() >= 3) {
            this.e.C(obj);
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
        return ma2.W;
    }
}
