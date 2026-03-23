package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.f;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class tx0 extends f {
    protected String F0;
    protected String G0;
    protected int H0;
    protected boolean I0;
    protected String J0;
    protected View.OnClickListener K0;
    protected String L0;
    protected View.OnClickListener M0;

    public void C2() {
        this.F0 = null;
        this.G0 = null;
        this.H0 = 0;
        this.I0 = false;
        this.J0 = null;
        this.K0 = null;
        this.L0 = null;
        this.M0 = null;
    }

    public tx0 D2(String str, View.OnClickListener onClickListener) {
        this.L0 = str;
        this.M0 = onClickListener;
        return this;
    }

    public tx0 E2(String str) {
        this.G0 = str;
        return this;
    }

    public tx0 F2(int i) {
        this.H0 = i;
        this.I0 = false;
        return this;
    }

    public tx0 G2(String str) {
        this.F0 = str;
        return this;
    }

    public tx0 H2(String str, View.OnClickListener onClickListener) {
        this.J0 = str;
        this.K0 = onClickListener;
        return this;
    }

    public tx0 I2() {
        this.I0 = true;
        return this;
    }

    protected void J2() {
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        TextView textView = (TextView) s0.findViewById(R.id.message);
        TextView textView2 = (TextView) s0.findViewById(R.id.description);
        View findViewById = s0.findViewById(R.id.progress);
        ImageView imageView = (ImageView) s0.findViewById(R.id.result_ic);
        TextView textView3 = (TextView) s0.findViewById(R.id.button_ok);
        TextView textView4 = (TextView) s0.findViewById(R.id.button_cancel);
        String str = this.F0;
        if (str == null || str.isEmpty()) {
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else if (textView != null) {
            textView.setText(this.F0);
            textView.setVisibility(0);
        }
        String str2 = this.G0;
        if (str2 == null || str2.isEmpty()) {
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        } else if (textView2 != null) {
            textView2.setText(this.G0);
            textView2.setVisibility(0);
        }
        if (findViewById != null) {
            findViewById.setVisibility(this.I0 ? 0 : 8);
        }
        if (imageView != null) {
            int i = this.H0;
            if (i != 0) {
                imageView.setImageResource(i);
            }
            imageView.setVisibility((this.I0 && this.H0 == 0) ? 8 : 0);
        }
        if (textView3 != null) {
            String str3 = this.J0;
            if (str3 == null || str3.isEmpty()) {
                textView3.setVisibility(8);
            } else {
                textView3.setText(this.J0);
                textView3.setOnClickListener(this.K0);
                textView3.setVisibility(0);
            }
        }
        if (textView4 != null) {
            String str4 = this.L0;
            if (str4 == null || str4.isEmpty()) {
                textView4.setVisibility(8);
            } else {
                textView4.setText(this.L0);
                textView4.setOnClickListener(this.M0);
                textView4.setVisibility(0);
            }
        }
        View findViewById2 = s0.findViewById(R.id.divider);
        if (textView3 == null || textView4 == null || textView3.getVisibility() != 0 || textView4.getVisibility() != 0) {
            findViewById2.setVisibility(8);
        } else {
            findViewById2.setVisibility(0);
        }
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void O0(Bundle bundle) {
        super.O0(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_otp_process, viewGroup);
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        J2();
    }
}
