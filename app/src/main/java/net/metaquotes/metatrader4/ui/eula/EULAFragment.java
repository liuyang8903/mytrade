package net.metaquotes.metatrader4.ui.eula;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import defpackage.bg1;
import defpackage.e11;
import defpackage.e21;
import defpackage.h93;
import defpackage.i80;
import defpackage.jg2;
import defpackage.rl0;
import defpackage.v03;
import defpackage.zi0;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.ui.eula.EULAFragment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class EULAFragment extends b {
    jg2 K0;
    bg1 L0;
    h93 M0;

    private void I2() {
        System.exit(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J2(View view) {
        O2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K2(View view) {
        I2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L2(String str) {
        str.getClass();
        if (str.equals("link-eula")) {
            M2();
        } else if (str.equals("link-policy")) {
            N2();
        }
    }

    private void M2() {
        this.L0.b(R1(), "https://www.metaquotes.net/licenses/mobile/mt4");
    }

    private void N2() {
        this.L0.b(R1(), String.format("https://www.metaquotes.net/%s/legal/policies", this.M0.b(R1())));
    }

    private void O2() {
        new zi0().c(rl0.o);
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
        v03.g(textView, 1);
        v03.f(textView, 12, 18, 1, 2);
        textView3.setOnClickListener(new View.OnClickListener() { // from class: vi0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                EULAFragment.this.J2(view2);
            }
        });
        textView4.setOnClickListener(new View.OnClickListener() { // from class: wi0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                EULAFragment.this.K2(view2);
            }
        });
        if (view.getLayoutDirection() == 1) {
            textView2.setGravity(5);
        }
        textView2.setText(e11.b(o0(R.string.eula_welcome_main), i80.c(R1(), R.color.eula_link_color), new e21() { // from class: xi0
            @Override // defpackage.e21
            public final void a(Object obj) {
                EULAFragment.this.L2((String) obj);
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
        return aVar;
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends Dialog {
        a(Context context) {
            super(context);
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
        }
    }
}
