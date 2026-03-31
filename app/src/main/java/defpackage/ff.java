package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;
import defpackage.le2;
import java.util.List;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.NotificationsBase;
import net.metaquotes.channels.e2;
import net.metaquotes.channels.q;
import net.metaquotes.channels.w;
import net.metaquotes.channels.x;
import net.metaquotes.channels.z;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ff extends q {
    private int e;
    private final e2 f;
    private final NotificationsBase g;
    private final mr h;
    private final wb i;
    private z j;
    private EditText k;
    private ViewGroup l;
    private TabLayout m;
    private ProgressBar n;
    private View o;
    private View p;
    private ImageView q;
    private String r;
    private boolean s;
    private qy1 t;
    private final pa3 u;
    private final qy1 v;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements qy1 {
        a() {
        }

        @Override // defpackage.qy1
        public /* synthetic */ void a(Object obj) {
            py1.b(this, obj);
        }

        @Override // defpackage.qy1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(w wVar) {
            if (wVar instanceof w.a) {
                w.a aVar = (w.a) wVar;
                ChatDialog d = aVar.d();
                if (aVar.l() == 3) {
                    ff.this.f.W0(d);
                }
                if (ff.this.t != null) {
                    ff.this.t.b(new Pair(wVar, Long.valueOf(d.lastAccess)));
                }
            }
        }
    }

    public ff(Activity activity, Context context, View view, e2 e2Var, NotificationsBase notificationsBase, mr mrVar, wb wbVar) {
        super(activity, context, view);
        this.e = 3;
        this.u = new pa3();
        this.v = new a();
        this.f = e2Var;
        this.g = notificationsBase;
        this.h = mrVar;
        this.i = wbVar;
        A();
    }

    private void A() {
        F();
        E();
        D();
        C();
        B();
    }

    private void B() {
        this.o = b(ma2.a1);
    }

    private void C() {
        this.n = (ProgressBar) b(ma2.B3);
    }

    private void D() {
        RecyclerView recyclerView = (RecyclerView) b(ma2.o3);
        z zVar = new z(this.f, this.g);
        this.j = zVar;
        zVar.i0();
        this.j.h0();
        this.j.p0(this.v);
        recyclerView.setAdapter(this.j);
        recyclerView.setItemAnimator(null);
    }

    private void E() {
        ImageView imageView = (ImageView) b(ma2.z3);
        this.q = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: cf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ff.this.G(view);
            }
        });
        EditText editText = (EditText) b(ma2.Q0);
        this.k = editText;
        editText.addTextChangedListener(new b21() { // from class: df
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
                ff.this.H(str);
            }
        });
        this.l = (ViewGroup) b(ma2.R0);
    }

    private void F() {
        TabLayout tabLayout = (TabLayout) b(ma2.X3);
        this.m = tabLayout;
        tabLayout.h(new z11() { // from class: af
            @Override // com.google.android.material.tabs.TabLayout.c
            public /* synthetic */ void a(TabLayout.g gVar) {
                y11.a(this, gVar);
            }

            @Override // com.google.android.material.tabs.TabLayout.c
            public /* synthetic */ void b(TabLayout.g gVar) {
                y11.b(this, gVar);
            }

            @Override // com.google.android.material.tabs.TabLayout.c
            public /* synthetic */ void c(TabLayout.g gVar) {
                y11.c(this, gVar);
            }

            @Override // defpackage.z11
            public final void d(TabLayout.g gVar) {
                ff.this.I(gVar);
            }
        });
        this.p = b(ma2.F3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(View view) {
        this.k.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(String str) {
        p(this.q, !TextUtils.isEmpty(str));
        P(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(TabLayout.g gVar) {
        this.e = gVar.g() == 0 ? 3 : gVar.g() == 1 ? 2 : 1;
        P(this.r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(le2 le2Var) {
        ProgressBar progressBar = this.n;
        le2.a f = le2Var.f();
        le2.a aVar = le2.a.LOADING;
        p(progressBar, f == aVar);
        if (le2Var.f() == aVar) {
            h(this.o);
            this.j.K();
        } else if (le2Var.f() == le2.a.SUCCESS) {
            this.j.S(new x().a((List) le2Var.d(), this.f, this.i, this.a.getResources()));
            p(this.o, ((List) le2Var.d()).isEmpty());
        } else if (le2Var.f() == le2.a.ERROR) {
            o(this.o);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(String str) {
        this.h.c(str, this.e, this.s, new e21() { // from class: ef
            @Override // defpackage.e21
            public final void a(Object obj) {
                ff.this.J((le2) obj);
            }
        });
    }

    public void K() {
        this.s = true;
    }

    public void L(qy1 qy1Var) {
        this.t = qy1Var;
    }

    public void M(int i) {
        this.e = i;
    }

    public void N(boolean z) {
        super.q(z);
        if (z) {
            p5.D(this.d, 200, 150);
            if (k(this.l)) {
                this.k.requestFocus();
            }
        } else {
            sc3.c(this.b.getWindow(), this.k);
            this.k.clearFocus();
            this.r = null;
        }
        this.k.getText().clear();
    }

    public void O() {
        o(this.l);
    }

    public void P(String str) {
        this.r = str;
        this.d.removeCallbacks(this.u);
        this.j.K();
        h(this.o);
        boolean z = TextUtils.isEmpty(str) || str.length() < 3;
        p(this.n, !z);
        if (z) {
            return;
        }
        this.u.b(str).a(new e21() { // from class: bf
            @Override // defpackage.e21
            public final void a(Object obj) {
                ff.this.Q((String) obj);
            }
        });
        this.d.postDelayed(this.u, 300L);
    }

    @Override // net.metaquotes.channels.q
    protected int c() {
        return ma2.H0;
    }

    public void z() {
        i(this.m, this.p);
    }
}
