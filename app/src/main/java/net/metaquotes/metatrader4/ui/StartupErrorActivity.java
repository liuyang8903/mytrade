package net.metaquotes.metatrader4.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import defpackage.et2;
import defpackage.kd2;
import defpackage.la0;
import defpackage.lv0;
import defpackage.ra1;
import defpackage.x91;
import defpackage.xb3;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.Journal;
import net.metaquotes.metatrader4.ui.StartupErrorActivity;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class StartupErrorActivity extends Hilt_StartupErrorActivity {
    private final ra1 R = new e0(kd2.b(et2.class), new b(this), new a(this), new c(null, this));

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends x91 implements lv0 {
        final /* synthetic */ ComponentActivity m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ComponentActivity componentActivity) {
            super(0);
            this.m = componentActivity;
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final f0.c invoke() {
            return this.m.i();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b extends x91 implements lv0 {
        final /* synthetic */ ComponentActivity m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ComponentActivity componentActivity) {
            super(0);
            this.m = componentActivity;
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final xb3 invoke() {
            return this.m.r();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c extends x91 implements lv0 {
        final /* synthetic */ lv0 m;
        final /* synthetic */ ComponentActivity n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(lv0 lv0Var, ComponentActivity componentActivity) {
            super(0);
            this.m = lv0Var;
            this.n = componentActivity;
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final la0 invoke() {
            la0 la0Var;
            lv0 lv0Var = this.m;
            return (lv0Var == null || (la0Var = (la0) lv0Var.invoke()) == null) ? this.n.j() : la0Var;
        }
    }

    private final void C0() {
        Journal.flush();
        finish();
        System.exit(-1);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D0(StartupErrorActivity startupErrorActivity, View view) {
        startupErrorActivity.C0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E0(StartupErrorActivity startupErrorActivity, View view) {
        startupErrorActivity.B0().m(startupErrorActivity);
    }

    public final et2 B0() {
        return (et2) this.R.getValue();
    }

    @Override // net.metaquotes.metatrader4.ui.Hilt_StartupErrorActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_startup_error);
        ((Button) findViewById(R.id.btn_close)).setOnClickListener(new View.OnClickListener() { // from class: ws2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StartupErrorActivity.D0(StartupErrorActivity.this, view);
            }
        });
        ((Button) findViewById(R.id.btn_send)).setOnClickListener(new View.OnClickListener() { // from class: xs2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StartupErrorActivity.E0(StartupErrorActivity.this, view);
            }
        });
        ((TextView) findViewById(R.id.label)).setText(B0().l(this));
    }
}
