package net.metaquotes.metatrader4.ui.eula;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import defpackage.c70;
import defpackage.e62;
import defpackage.ej0;
import defpackage.rv2;
import defpackage.rw0;
import defpackage.so2;
import defpackage.sx0;
import defpackage.ug0;
import defpackage.za1;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.ui.eula.EULAFragment;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class EULAFragment extends b {
    e62 K0;
    za1 L0;
    rv2 M0;

    private void J2() {
        System.exit(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K2(View view) {
        P2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L2(View view) {
        J2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M2(String str) {
        str.getClass();
        if (str.equals("link-eula")) {
            N2();
        } else if (str.equals("link-policy")) {
            O2();
        }
    }

    private void N2() {
        this.L0.b(R1(), "https://www.metaquotes.net/licenses/mobile/mt4");
    }

    private void O2() {
        this.L0.b(R1(), String.format("https://www.metaquotes.net/%s/legal/policies", this.M0.b(R1())));
    }

    private void P2() {
        new ug0().c(ej0.o);
        this.K0.c(this);
        this.K0.d(R.id.content, R.id.nav_open_account_dialog, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.dialog_eula, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        TextView textView = (TextView) view.findViewById(R.id.dialog_title);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_descr_main);
        TextView textView3 = (TextView) view.findViewById(R.id.accept_button);
        TextView textView4 = (TextView) view.findViewById(R.id.decline_button);
        so2.i(textView, 1);
        so2.h(textView, 12, 18, 1, 2);
        textView3.setOnClickListener(new View.OnClickListener() { // from class: qg0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                EULAFragment.this.K2(view2);
            }
        });
        textView4.setOnClickListener(new View.OnClickListener() { // from class: rg0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                EULAFragment.this.L2(view2);
            }
        });
        if (view.getLayoutDirection() == 1) {
            textView2.setGravity(5);
        }
        textView2.setText(rw0.b(o0(R.string.eula_welcome_main), c70.c(R1(), R.color.eula_link_color), new sx0() { // from class: sg0
            @Override // defpackage.sx0
            public final void a(Object obj) {
                EULAFragment.this.M2((String) obj);
            }
        }));
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
    }

    @Override // androidx.fragment.app.f
    public Dialog s2(Bundle bundle) {
        a aVar = new a(R1());
        aVar.requestWindowFeature(1);
        aVar.setCanceledOnTouchOutside(false);
        aVar.setCancelable(false);
        Window window = aVar.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        return aVar;
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends Dialog {
        a(Context context) {
            super(context);
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
        }
    }
}
