package defpackage;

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
import defpackage.dr;
import defpackage.h22;
import defpackage.h3;
import defpackage.hr;
import java.util.Locale;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class yq extends m01 {
    e2 M0;
    s63 N0;
    private dr O0;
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
    private p11 e1;
    private long f1;
    private final m3 b1 = F(new h3(), new a3() { // from class: jq
        @Override // defpackage.a3
        public final void a(Object obj) {
            yq.this.L3((Uri) obj);
        }
    });
    private final m3 c1 = F(new k3(), new a3() { // from class: kq
        @Override // defpackage.a3
        public final void a(Object obj) {
            yq.this.K3((ActivityResult) obj);
        }
    });
    private final Runnable d1 = new Runnable() { // from class: lq
        @Override // java.lang.Runnable
        public final void run() {
            yq.this.G3();
        }
    };
    private Locale g1 = null;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[hr.a.values().length];
            a = iArr;
            try {
                iArr[hr.a.UPDATES_SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[hr.a.SHOW_SAVE_BUTTON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[hr.a.ERROR_TITLE_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[hr.a.ERROR_WRONG_INVITE_LINK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[hr.a.ERROR_INVITE_LINK_DUPLICATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[hr.a.ERROR_UNKNOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A3(String str) {
        this.O0.m(q3());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B3(String str) {
        this.O0.m(q3());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C3(String str) {
        this.O0.m(q3());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D3(View view) {
        J3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E3(CompoundButton compoundButton, boolean z) {
        p5.m(this.Q0, 200);
        S2(this.Q0, z && this.P0.isChannel());
        this.O0.m(q3());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F3(CompoundButton compoundButton, boolean z) {
        this.O0.m(q3());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G3() {
        if (p3() == null) {
            R3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H3(DialogInterface dialogInterface, int i) {
        if (i == 0) {
            M3();
        } else {
            R3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I3(y91 y91Var) {
        S3(y91Var.a());
    }

    private void J3() {
        if (p3() != null) {
            T3();
        } else {
            M3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K3(ActivityResult activityResult) {
        if (activityResult.b() != -1 || activityResult.a() == null) {
            return;
        }
        Intent a2 = activityResult.a();
        if (a2.getClipData() != null && a2.getClipData().getItemCount() > 0) {
            o3(a2.getClipData().getItemAt(0).getUri());
        } else if (a2.getData() != null) {
            o3(a2.getData());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L3(Uri uri) {
        if (uri != null) {
            o3(uri);
        }
    }

    private void M3() {
        if (h3.a.e()) {
            this.b1.a(new h22.a().b(h3.c.a).a());
        } else {
            this.c1.a(nu.g("image/*", false));
        }
    }

    private void N3() {
        J2(this.Y0);
        R2(this.Z0);
        this.O0.n(q3());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O3(Bitmap bitmap) {
        jb jbVar = new jb(N(), bitmap);
        jbVar.b();
        this.R0.setImageDrawable(jbVar);
        this.O0.m(q3());
    }

    private void R3() {
        String obj = this.S0.getText().toString();
        jb jbVar = new jb(N(), g53.b(obj), obj, null);
        jbVar.b();
        this.R0.setImageDrawable(jbVar);
        this.O0.m(q3());
    }

    private void S3(Locale locale) {
        this.g1 = locale;
        if (locale == null) {
            this.g1 = this.N0.getDefault();
        }
        this.a1.setText(r3(this.g1));
    }

    private void T3() {
        zh1 zh1Var = new zh1(N());
        zh1Var.E(new CharSequence[]{o0(hb2.P0), o0(hb2.H1)}, new DialogInterface.OnClickListener() { // from class: mq
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                yq.this.H3(dialogInterface, i);
            }
        });
        zh1Var.w();
    }

    private void U3(Locale locale) {
        ea1 i3 = new ea1().h3(locale == null ? null : locale.toString()).i3(new e21() { // from class: oq
            @Override // defpackage.e21
            public final void a(Object obj) {
                yq.this.I3((y91) obj);
            }
        });
        i3.A2(M(), i3.I2());
    }

    private void o3(Uri uri) {
        Bitmap s = e2.s(N(), uri);
        if (s == null) {
            Toast.makeText(N(), hb2.L, 1).show();
        } else {
            lu f3 = new lu().e3(s).f3(new e21() { // from class: nq
                @Override // defpackage.e21
                public final void a(Object obj) {
                    yq.this.O3((Bitmap) obj);
                }
            });
            f3.A2(M(), f3.I2());
        }
    }

    private Bitmap p3() {
        if (this.R0.getDrawable() instanceof jb) {
            return ((jb) this.R0.getDrawable()).a();
        }
        return null;
    }

    private dr.a q3() {
        boolean isChecked = this.W0.isChecked();
        boolean isChecked2 = this.X0.isChecked();
        String obj = this.S0.getText().toString();
        String obj2 = this.T0.getText().toString();
        String obj3 = this.U0.getText().toString();
        String obj4 = isChecked ? this.V0.getText().toString() : "";
        if (this.g1 == null) {
            this.g1 = this.N0.getDefault();
        }
        return new dr.a(this.f1, obj, obj2, obj3, obj4, isChecked2, isChecked, ou.a(this.g1), p3());
    }

    private String r3(Locale locale) {
        if (locale == null) {
            locale = this.N0.getDefault();
        }
        return this.N0.getDisplayName(locale);
    }

    private boolean s3() {
        ChatDialog J = this.M0.J(this.f1);
        this.P0 = J;
        if (J != null) {
            return true;
        }
        n2();
        return false;
    }

    private void t3() {
        dr drVar = (dr) new f0(this).b(dr.class);
        this.O0 = drVar;
        drVar.p(this.P0);
        this.O0.j().j(t0(), new zx1() { // from class: iq
            @Override // defpackage.zx1
            public final void d(Object obj) {
                yq.this.v3((hr) obj);
            }
        });
    }

    private void u3() {
        F2(ma2.A).setOnClickListener(new View.OnClickListener() { // from class: hq
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                yq.this.y3(view);
            }
        });
        this.R0 = (ImageView) F2(ma2.m);
        this.S0 = (EditText) F2(ma2.S0);
        this.T0 = (EditText) F2(ma2.N0);
        this.U0 = (EditText) F2(ma2.P0);
        this.Q0 = (ViewGroup) F2(ma2.G1);
        this.V0 = (EditText) F2(ma2.O0);
        this.a1 = (TextView) F2(ma2.A0);
        this.W0 = (SwitchCompat) F2(ma2.T3);
        this.X0 = (SwitchCompat) F2(ma2.Q3);
        this.Y0 = (Button) F2(ma2.I);
        this.Z0 = F2(ma2.W1);
        this.S0.setText(this.P0.name);
        this.S0.addTextChangedListener(new b21() { // from class: pq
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
                yq.this.z3(str);
            }
        });
        this.T0.setText(this.P0.description);
        this.T0.addTextChangedListener(new b21() { // from class: qq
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
                yq.this.A3(str);
            }
        });
        this.U0.setText(this.P0.links);
        this.U0.addTextChangedListener(new b21() { // from class: rq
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
                yq.this.B3(str);
            }
        });
        this.V0.setText(this.P0.inviteLink);
        this.V0.addTextChangedListener(new b21() { // from class: sq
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
                yq.this.C3(str);
            }
        });
        if (!this.P0.isChannel() || !this.P0.isPublic()) {
            J2(this.Q0);
        }
        fn.b(this.P0).c(this.R0).e();
        this.R0.setOnClickListener(new View.OnClickListener() { // from class: tq
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                yq.this.D3(view);
            }
        });
        this.W0.setChecked(this.P0.isPublic());
        this.W0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: uq
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                yq.this.E3(compoundButton, z);
            }
        });
        this.X0.setChecked(this.P0.isLimited());
        this.X0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: vq
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                yq.this.F3(compoundButton, z);
            }
        });
        if (!this.P0.isGroup()) {
            K2(this.X0, F2(ma2.R3));
        }
        Locale i = this.O0.i(this.P0.language);
        this.g1 = i;
        S3(i);
        this.a1.setOnClickListener(new View.OnClickListener() { // from class: wq
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                yq.this.w3(view);
            }
        });
        this.Y0.setOnClickListener(new View.OnClickListener() { // from class: xq
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                yq.this.x3(view);
            }
        });
        this.O0.o(q3());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v3(hr hrVar) {
        J2(this.Z0);
        R2(this.Y0);
        switch (a.a[hrVar.a.ordinal()]) {
            case 1:
                n2();
                break;
            case 2:
                S2(this.Y0, ((Boolean) hrVar.b).booleanValue());
                break;
            case 3:
                this.S0.setError(o0(hb2.g1));
                break;
            case 4:
                this.V0.setError(o0(hb2.K));
                break;
            case 5:
                this.V0.setError(o0(hb2.J));
                break;
            case 6:
                O2(hb2.L);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w3(View view) {
        U3(this.g1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x3(View view) {
        N3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y3(View view) {
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z3(String str) {
        this.O0.m(q3());
        this.S0.removeCallbacks(this.d1);
        this.S0.postDelayed(this.d1, 400L);
    }

    @Override // defpackage.kg
    protected int H2() {
        return za2.e;
    }

    @Override // defpackage.kg
    public String I2() {
        return yq.class.getSimpleName();
    }

    @Override // defpackage.kg
    protected void L2() {
        if (s3()) {
            t3();
            u3();
        }
    }

    public yq P3(long j) {
        this.f1 = j;
        return this;
    }

    public yq Q3(p11 p11Var) {
        this.e1 = p11Var;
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

    @Override // defpackage.lg, androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        this.O0.q();
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        this.O0.r();
    }

    @Override // androidx.fragment.app.f, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        p11 p11Var = this.e1;
        if (p11Var != null) {
            p11Var.a();
        }
    }
}
