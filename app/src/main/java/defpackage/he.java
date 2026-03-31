package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.dl0;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.metaquotes.channels.e2;
import net.metaquotes.channels.q;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class he extends q implements v11 {
    private e2 e;
    private s63 f;
    private vz g;
    private RecyclerView h;
    private pz i;
    private ImageView j;
    private EditText k;
    private EditText l;
    private EditText m;
    private SwitchCompat n;
    private SwitchCompat o;
    private View p;
    private p11 q;
    private Runnable r;
    private TextView s;
    private Locale t;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[dl0.a.values().length];
            a = iArr;
            try {
                iArr[dl0.a.ADMIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[dl0.a.MODERATOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[dl0.a.WRITER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public he(Context context, Activity activity, View view, e2 e2Var, s63 s63Var, vz vzVar) {
        super(activity, context, view);
        this.r = new Runnable() { // from class: yd
            @Override // java.lang.Runnable
            public final void run() {
                he.this.K();
            }
        };
        this.t = null;
        this.e = e2Var;
        this.f = s63Var;
        this.g = vzVar;
        D();
    }

    private Bitmap B() {
        if (this.j.getDrawable() instanceof jb) {
            return ((jb) this.j.getDrawable()).a();
        }
        return null;
    }

    private String C(Locale locale) {
        if (locale == null) {
            locale = this.f.getDefault();
        }
        return this.f.getDisplayName(locale);
    }

    private void D() {
        F();
        O();
    }

    private void E() {
        RecyclerView recyclerView = (RecyclerView) b(ma2.j3);
        this.h = recyclerView;
        recyclerView.setItemAnimator(null);
        pz Z = new pz(this.e).Z(new e21() { // from class: de
            @Override // defpackage.e21
            public final void a(Object obj) {
                he.this.U((dl0.a) obj);
            }
        });
        this.i = Z;
        this.h.setAdapter(Z);
    }

    private void F() {
        this.j = (ImageView) b(ma2.m);
        this.k = (EditText) b(ma2.S0);
        this.l = (EditText) b(ma2.N0);
        this.m = (EditText) b(ma2.P0);
        this.n = (SwitchCompat) b(ma2.T3);
        this.o = (SwitchCompat) b(ma2.Q3);
        this.p = b(ma2.E);
        TextView textView = (TextView) b(ma2.A0);
        this.s = textView;
        textView.setText(C(this.t));
        this.k.addTextChangedListener(new b21() { // from class: zd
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
                he.this.G(str);
            }
        });
        this.j.setOnClickListener(new View.OnClickListener() { // from class: ae
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                he.this.H(view);
            }
        });
        this.s.setOnClickListener(new View.OnClickListener() { // from class: be
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                he.this.I(view);
            }
        });
        this.p.setOnClickListener(new View.OnClickListener() { // from class: ce
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                he.this.J(view);
            }
        });
        E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(String str) {
        this.k.removeCallbacks(this.r);
        this.k.postDelayed(this.r, 400L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(View view) {
        P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(View view) {
        W(this.t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(View view) {
        Q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K() {
        if (B() == null) {
            R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(List list) {
        this.i.S(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(DialogInterface dialogInterface, int i) {
        if (i != 0) {
            R();
            return;
        }
        p11 p11Var = this.q;
        if (p11Var != null) {
            p11Var.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(y91 y91Var) {
        T(y91Var.a());
    }

    private void O() {
        this.i.S(this.g.c());
    }

    private void P() {
        if (B() != null) {
            V();
            return;
        }
        p11 p11Var = this.q;
        if (p11Var != null) {
            p11Var.a();
        }
    }

    private void Q() {
        if (Y()) {
            boolean isChecked = this.n.isChecked();
            boolean isChecked2 = this.o.isChecked();
            String obj = this.k.getText().toString();
            String obj2 = this.l.getText().toString();
            List X = X(this.m.getText().toString());
            Bitmap B = B();
            if (this.t == null) {
                this.t = this.f.getDefault();
            }
            du duVar = new du(obj, obj2, isChecked, isChecked2, X, this.t);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (dl0 dl0Var : this.i.N()) {
                if (dl0Var.d() == 2) {
                    arrayList3.add(dl0Var);
                }
            }
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj3 = arrayList3.get(i);
                i++;
                dl0 dl0Var2 = (dl0) obj3;
                if (dl0Var2.d() == 2) {
                    arrayList.add(Long.valueOf(dl0Var2.id));
                    int i2 = a.a[dl0Var2.b().ordinal()];
                    if (i2 == 1) {
                        arrayList2.add(7L);
                    } else if (i2 == 2) {
                        arrayList2.add(3L);
                    } else if (i2 != 3) {
                        arrayList2.add(0L);
                    } else {
                        arrayList2.add(1L);
                    }
                }
            }
            this.e.B(duVar, B, arrayList, arrayList2);
        }
    }

    private void R() {
        if (this.k.getText().toString().isEmpty()) {
            this.j.setImageResource(ea2.a);
            return;
        }
        String obj = this.k.getText().toString();
        jb jbVar = new jb(this.a, g53.b(obj), obj, null);
        jbVar.b();
        this.j.setImageDrawable(jbVar);
    }

    private void T(Locale locale) {
        this.t = locale;
        if (this.s == null) {
            return;
        }
        if (locale == null) {
            this.t = this.f.getDefault();
        }
        this.s.setText(C(this.t));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U(dl0.a aVar) {
        m(new vm().w3(-1L).z3(aVar).y3(this.i.N()).v3(new e21() { // from class: ge
            @Override // defpackage.e21
            public final void a(Object obj) {
                he.this.L((List) obj);
            }
        }));
    }

    private void V() {
        zh1 zh1Var = new zh1(this.a);
        zh1Var.E(new CharSequence[]{this.a.getString(hb2.P0), this.a.getString(hb2.H1)}, new DialogInterface.OnClickListener() { // from class: fe
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                he.this.M(dialogInterface, i);
            }
        });
        zh1Var.w();
    }

    private void W(Locale locale) {
        m(new ea1().h3(locale == null ? null : locale.toString()).i3(new e21() { // from class: ee
            @Override // defpackage.e21
            public final void a(Object obj) {
                he.this.N((y91) obj);
            }
        }));
    }

    private List X(String str) {
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (charAt != ' ' && charAt != ',') {
                    sb.append(charAt);
                } else if (sb.length() > 0) {
                    try {
                        arrayList.add(URI.create(sb.toString()));
                        sb = new StringBuilder();
                    } catch (Exception unused) {
                        sb = new StringBuilder();
                    }
                }
            }
            if (sb.length() > 0) {
                try {
                    arrayList.add(URI.create(sb.toString()));
                } catch (Exception unused2) {
                }
            }
        }
        return arrayList;
    }

    private boolean Y() {
        boolean isEmpty = TextUtils.isEmpty(this.k.getText());
        boolean z = !isEmpty;
        if (isEmpty) {
            this.k.setError(e(hb2.g1));
        }
        return z;
    }

    public he S(p11 p11Var) {
        this.q = p11Var;
        return this;
    }

    @Override // defpackage.v11
    public void a(Bitmap bitmap) {
        jb jbVar = new jb(this.a, bitmap);
        jbVar.b();
        this.j.setImageDrawable(jbVar);
    }

    @Override // net.metaquotes.channels.q
    protected int c() {
        return ma2.V;
    }
}
