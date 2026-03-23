package defpackage;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.SwitchCompat;
import androidx.lifecycle.f0;
import defpackage.bu1;
import defpackage.lq;
import defpackage.o3;
import defpackage.pq;
import java.util.Locale;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class gq extends zv0 {
    d2 M0;
    kt2 N0;
    private lq O0;
    private ChatDialog P0;
    private ViewGroup Q0;
    private ImageView R0;
    private EditText S0;
    private EditText T0;
    private EditText U0;
    private EditText V0;
    private SwitchCompat W0;
    private SwitchCompat X0;
    private Button Y0;
    private View Z0;
    private TextView a1;
    private dx0 e1;
    private long f1;
    private final t3 b1 = D(new o3(), new h3() { // from class: rp
        @Override // defpackage.h3
        public final void a(Object obj) {
            gq.this.M3((Uri) obj);
        }
    });
    private final t3 c1 = D(new r3(), new h3() { // from class: sp
        @Override // defpackage.h3
        public final void a(Object obj) {
            gq.this.L3((ActivityResult) obj);
        }
    });
    private final Runnable d1 = new Runnable() { // from class: tp
        @Override // java.lang.Runnable
        public final void run() {
            gq.this.H3();
        }
    };
    private Locale g1 = null;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[pq.a.values().length];
            a = iArr;
            try {
                iArr[pq.a.UPDATES_SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[pq.a.SHOW_SAVE_BUTTON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[pq.a.ERROR_TITLE_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[pq.a.ERROR_WRONG_INVITE_LINK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[pq.a.ERROR_INVITE_LINK_DUPLICATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[pq.a.ERROR_UNKNOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A3(String str) {
        this.O0.t(r3());
        this.S0.removeCallbacks(this.d1);
        this.S0.postDelayed(this.d1, 400L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B3(String str) {
        this.O0.t(r3());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C3(String str) {
        this.O0.t(r3());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D3(String str) {
        this.O0.t(r3());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E3(View view) {
        K3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F3(CompoundButton compoundButton, boolean z) {
        o5.m(this.Q0, 200);
        T2(this.Q0, z && this.P0.isChannel());
        this.O0.t(r3());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G3(CompoundButton compoundButton, boolean z) {
        this.O0.t(r3());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H3() {
        if (q3() == null) {
            S3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I3(DialogInterface dialogInterface, int i) {
        if (i == 0) {
            N3();
        } else {
            S3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J3(a51 a51Var) {
        T3(a51Var.a());
    }

    private void K3() {
        if (q3() != null) {
            U3();
        } else {
            N3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L3(ActivityResult activityResult) {
        if (activityResult.b() != -1 || activityResult.a() == null) {
            return;
        }
        Intent a2 = activityResult.a();
        if (a2.getClipData() != null && a2.getClipData().getItemCount() > 0) {
            p3(a2.getClipData().getItemAt(0).getUri());
        } else if (a2.getData() != null) {
            p3(a2.getData());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M3(Uri uri) {
        if (uri != null) {
            p3(uri);
        }
    }

    private void N3() {
        if (o3.a.e()) {
            this.b1.a(new bu1.a().b(o3.c.a).a());
        } else {
            this.c1.a(vt.g("image/*", false));
        }
    }

    private void O3() {
        K2(this.Y0);
        S2(this.Z0);
        this.O0.u(r3());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P3(Bitmap bitmap) {
        fb fbVar = new fb(N(), bitmap);
        fbVar.b();
        this.R0.setImageDrawable(fbVar);
        this.O0.t(r3());
    }

    private void S3() {
        String obj = this.S0.getText().toString();
        fb fbVar = new fb(N(), ns2.b(obj), obj, null);
        fbVar.b();
        this.R0.setImageDrawable(fbVar);
        this.O0.t(r3());
    }

    private void T3(Locale locale) {
        this.g1 = locale;
        if (locale == null) {
            this.g1 = this.N0.getDefault();
        }
        this.a1.setText(s3(this.g1));
    }

    private void U3() {
        AlertDialog.Builder builder = new AlertDialog.Builder(N());
        builder.setItems(new CharSequence[]{o0(x12.P0), o0(x12.H1)}, new DialogInterface.OnClickListener() { // from class: up
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                gq.this.I3(dialogInterface, i);
            }
        });
        builder.show();
    }

    private void V3(Locale locale) {
        g51 j3 = new g51().i3(locale == null ? null : locale.toString()).j3(new sx0() { // from class: wp
            @Override // defpackage.sx0
            public final void a(Object obj) {
                gq.this.J3((a51) obj);
            }
        });
        j3.B2(M(), j3.J2());
    }

    private void p3(Uri uri) {
        Bitmap s = d2.s(N(), uri);
        if (s == null) {
            Toast.makeText(N(), x12.L, 1).show();
        } else {
            tt g3 = new tt().f3(s).g3(new sx0() { // from class: vp
                @Override // defpackage.sx0
                public final void a(Object obj) {
                    gq.this.P3((Bitmap) obj);
                }
            });
            g3.B2(M(), g3.J2());
        }
    }

    private Bitmap q3() {
        if (this.R0.getDrawable() instanceof fb) {
            return ((fb) this.R0.getDrawable()).a();
        }
        return null;
    }

    private lq.a r3() {
        boolean isChecked = this.W0.isChecked();
        boolean isChecked2 = this.X0.isChecked();
        String obj = this.S0.getText().toString();
        String obj2 = this.T0.getText().toString();
        String obj3 = this.U0.getText().toString();
        String obj4 = isChecked ? this.V0.getText().toString() : "";
        if (this.g1 == null) {
            this.g1 = this.N0.getDefault();
        }
        return new lq.a(this.f1, obj, obj2, obj3, obj4, isChecked2, isChecked, wt.a(this.g1), q3());
    }

    private String s3(Locale locale) {
        if (locale == null) {
            locale = this.N0.getDefault();
        }
        return this.N0.getDisplayName(locale);
    }

    private boolean t3() {
        ChatDialog J = this.M0.J(this.f1);
        this.P0 = J;
        if (J != null) {
            return true;
        }
        n2();
        return false;
    }

    private void u3() {
        lq lqVar = (lq) new f0(this).b(lq.class);
        this.O0 = lqVar;
        lqVar.w(this.P0);
        E().a(this.O0);
        this.O0.q().j(t0(), new yp1() { // from class: qp
            @Override // defpackage.yp1
            public final void d(Object obj) {
                gq.this.w3((pq) obj);
            }
        });
    }

    private void v3() {
        G2(c12.C).setOnClickListener(new View.OnClickListener() { // from class: pp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                gq.this.z3(view);
            }
        });
        this.R0 = (ImageView) G2(c12.m);
        this.S0 = (EditText) G2(c12.X0);
        this.T0 = (EditText) G2(c12.S0);
        this.U0 = (EditText) G2(c12.U0);
        this.Q0 = (ViewGroup) G2(c12.L1);
        this.V0 = (EditText) G2(c12.T0);
        this.a1 = (TextView) G2(c12.D0);
        this.W0 = (SwitchCompat) G2(c12.Z3);
        this.X0 = (SwitchCompat) G2(c12.W3);
        this.Y0 = (Button) G2(c12.L);
        this.Z0 = G2(c12.b2);
        this.S0.setText(this.P0.name);
        this.S0.addTextChangedListener(new px0() { // from class: xp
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
                gq.this.A3(str);
            }
        });
        this.T0.setText(this.P0.description);
        this.T0.addTextChangedListener(new px0() { // from class: yp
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
                gq.this.B3(str);
            }
        });
        this.U0.setText(this.P0.links);
        this.U0.addTextChangedListener(new px0() { // from class: zp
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
                gq.this.C3(str);
            }
        });
        this.V0.setText(this.P0.inviteLink);
        this.V0.addTextChangedListener(new px0() { // from class: aq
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
                gq.this.D3(str);
            }
        });
        if (!this.P0.isChannel() || !this.P0.isPublic()) {
            K2(this.Q0);
        }
        nm.b(this.P0).c(this.R0).e();
        this.R0.setOnClickListener(new View.OnClickListener() { // from class: bq
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                gq.this.E3(view);
            }
        });
        this.W0.setChecked(this.P0.isPublic());
        this.W0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: cq
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                gq.this.F3(compoundButton, z);
            }
        });
        this.X0.setChecked(this.P0.isLimited());
        this.X0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: dq
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                gq.this.G3(compoundButton, z);
            }
        });
        if (!this.P0.isGroup()) {
            L2(this.X0, G2(c12.X3));
        }
        Locale p = this.O0.p(this.P0.language);
        this.g1 = p;
        T3(p);
        this.a1.setOnClickListener(new View.OnClickListener() { // from class: eq
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                gq.this.x3(view);
            }
        });
        this.Y0.setOnClickListener(new View.OnClickListener() { // from class: fq
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                gq.this.y3(view);
            }
        });
        this.O0.v(r3());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w3(pq pqVar) {
        K2(this.Z0);
        S2(this.Y0);
        switch (a.a[pqVar.a.ordinal()]) {
            case 1:
                n2();
                break;
            case 2:
                T2(this.Y0, ((Boolean) pqVar.b).booleanValue());
                break;
            case 3:
                this.S0.setError(o0(x12.g1));
                break;
            case 4:
                this.V0.setError(o0(x12.K));
                break;
            case 5:
                this.V0.setError(o0(x12.J));
                break;
            case 6:
                P2(x12.L);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x3(View view) {
        V3(this.g1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y3(View view) {
        O3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z3(View view) {
        n2();
    }

    @Override // defpackage.cg
    protected int I2() {
        return p12.e;
    }

    @Override // defpackage.cg
    public String J2() {
        return gq.class.getSimpleName();
    }

    @Override // defpackage.cg
    protected void M2() {
        if (t3()) {
            u3();
            v3();
        }
    }

    public gq Q3(long j) {
        this.f1 = j;
        return this;
    }

    public gq R3(dx0 dx0Var) {
        this.e1 = dx0Var;
        return this;
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void V0() {
        super.V0();
        EditText editText = this.S0;
        if (editText != null) {
            editText.removeCallbacks(this.d1);
        }
    }

    @Override // androidx.fragment.app.f, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        dx0 dx0Var = this.e1;
        if (dx0Var != null) {
            dx0Var.a();
        }
    }
}
