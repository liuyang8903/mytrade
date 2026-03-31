package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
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
import java.util.regex.Pattern;
import net.metaquotes.channels.e2;
import net.metaquotes.channels.q;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class xd extends q implements v11 {
    private static final Pattern v = Pattern.compile("^[a-zA-Z][a-zA-Z0-9_-]{4,63}$");
    private e2 e;
    private s63 f;
    private vz g;
    private RecyclerView h;
    private pz i;
    private ViewGroup j;
    private ImageView k;
    private EditText l;
    private EditText m;
    private EditText n;
    private EditText o;
    private SwitchCompat p;
    private View q;
    private p11 r;
    private Runnable s;
    private TextView t;
    private Locale u;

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

    public xd(Context context, Activity activity, View view, e2 e2Var, s63 s63Var, vz vzVar) {
        super(activity, context, view);
        this.s = new Runnable() { // from class: nd
            @Override // java.lang.Runnable
            public final void run() {
                xd.this.M();
            }
        };
        this.u = null;
        this.e = e2Var;
        this.f = s63Var;
        this.g = vzVar;
        E();
    }

    private Bitmap C() {
        if (this.k.getDrawable() instanceof jb) {
            return ((jb) this.k.getDrawable()).a();
        }
        return null;
    }

    private String D(Locale locale) {
        if (locale == null) {
            locale = this.f.getDefault();
        }
        return this.f.getDisplayName(locale);
    }

    private void E() {
        G();
        Q();
    }

    private void F() {
        RecyclerView recyclerView = (RecyclerView) b(ma2.j3);
        this.h = recyclerView;
        recyclerView.setItemAnimator(null);
        pz Z = new pz(this.e).Z(new e21() { // from class: td
            @Override // defpackage.e21
            public final void a(Object obj) {
                xd.this.W((dl0.a) obj);
            }
        });
        this.i = Z;
        this.h.setAdapter(Z);
    }

    private void G() {
        this.k = (ImageView) b(ma2.m);
        this.l = (EditText) b(ma2.S0);
        this.m = (EditText) b(ma2.N0);
        this.n = (EditText) b(ma2.P0);
        this.j = (ViewGroup) b(ma2.G1);
        this.o = (EditText) b(ma2.O0);
        this.p = (SwitchCompat) b(ma2.T3);
        this.q = b(ma2.D);
        TextView textView = (TextView) b(ma2.A0);
        this.t = textView;
        textView.setText(D(this.u));
        this.l.addTextChangedListener(new b21() { // from class: od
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
                xd.this.H(str);
            }
        });
        this.k.setOnClickListener(new View.OnClickListener() { // from class: pd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                xd.this.I(view);
            }
        });
        this.p.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: qd
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                xd.this.J(compoundButton, z);
            }
        });
        this.t.setOnClickListener(new View.OnClickListener() { // from class: rd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                xd.this.K(view);
            }
        });
        this.q.setOnClickListener(new View.OnClickListener() { // from class: sd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                xd.this.L(view);
            }
        });
        F();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(String str) {
        this.l.removeCallbacks(this.s);
        this.l.postDelayed(this.s, 400L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(View view) {
        R();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(CompoundButton compoundButton, boolean z) {
        p5.m(this.j, 200);
        p(this.j, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(View view) {
        Y(this.u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(View view) {
        S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M() {
        if (C() == null) {
            T();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(List list) {
        this.i.S(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(DialogInterface dialogInterface, int i) {
        if (i != 0) {
            T();
            return;
        }
        p11 p11Var = this.r;
        if (p11Var != null) {
            p11Var.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(y91 y91Var) {
        V(y91Var.a());
    }

    private void Q() {
        this.i.S(this.g.c());
    }

    private void R() {
        if (C() != null) {
            X();
            return;
        }
        p11 p11Var = this.r;
        if (p11Var != null) {
            p11Var.a();
        }
    }

    private void S() {
        if (b0() && a0()) {
            boolean isChecked = this.p.isChecked();
            String obj = this.l.getText().toString();
            String obj2 = this.m.getText().toString();
            List Z = Z(this.n.getText().toString());
            String obj3 = isChecked ? this.o.getText().toString() : "";
            Bitmap C = C();
            Locale locale = this.u;
            if (locale == null) {
                locale = this.f.getDefault();
            }
            wn wnVar = new wn(obj, obj2, isChecked, Z, obj3, locale);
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
                Object obj4 = arrayList3.get(i);
                i++;
                dl0 dl0Var2 = (dl0) obj4;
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
            this.e.A(wnVar, C, arrayList, arrayList2);
        }
    }

    private void T() {
        if (this.l.getText().toString().isEmpty()) {
            this.k.setImageResource(ea2.a);
            return;
        }
        String obj = this.l.getText().toString();
        jb jbVar = new jb(this.a, g53.b(obj), obj, null);
        jbVar.b();
        this.k.setImageDrawable(jbVar);
    }

    private void V(Locale locale) {
        this.u = locale;
        if (this.t == null) {
            return;
        }
        if (locale == null) {
            this.u = this.f.getDefault();
        }
        this.t.setText(D(this.u));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(dl0.a aVar) {
        m(new vm().w3(-1L).z3(aVar).y3(this.i.N()).v3(new e21() { // from class: wd
            @Override // defpackage.e21
            public final void a(Object obj) {
                xd.this.N((List) obj);
            }
        }));
    }

    private void X() {
        zh1 zh1Var = new zh1(this.a);
        zh1Var.E(new CharSequence[]{this.a.getString(hb2.P0), this.a.getString(hb2.H1)}, new DialogInterface.OnClickListener() { // from class: vd
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                xd.this.O(dialogInterface, i);
            }
        });
        zh1Var.w();
    }

    private void Y(Locale locale) {
        m(new ea1().h3(locale == null ? null : locale.toString()).i3(new e21() { // from class: ud
            @Override // defpackage.e21
            public final void a(Object obj) {
                xd.this.P((y91) obj);
            }
        }));
    }

    private List Z(String str) {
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

    private boolean a0() {
        Editable text = this.o.getText();
        boolean z = true;
        if (this.p.isChecked() && !TextUtils.isEmpty(text) && !v.matcher(text).matches()) {
            z = false;
        }
        if (!z) {
            this.o.setError(e(hb2.K));
        }
        return z;
    }

    private boolean b0() {
        boolean isEmpty = TextUtils.isEmpty(this.l.getText());
        boolean z = !isEmpty;
        if (isEmpty) {
            this.l.setError(e(hb2.g1));
        }
        return z;
    }

    public xd U(p11 p11Var) {
        this.r = p11Var;
        return this;
    }

    @Override // defpackage.v11
    public void a(Bitmap bitmap) {
        jb jbVar = new jb(this.a, bitmap);
        jbVar.b();
        this.k.setImageDrawable(jbVar);
    }

    @Override // net.metaquotes.channels.q
    protected int c() {
        return ma2.U;
    }
}
