package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.f;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ux0 extends f {
    protected String F0;
    protected String G0;
    protected int H0;
    protected int I0;
    protected boolean J0;
    protected String K0;
    protected View.OnClickListener L0;
    protected String M0;
    protected View.OnClickListener N0;
    protected String O0;
    protected View.OnClickListener P0;

    public ux0 C2(int i, int i2) {
        this.H0 = i;
        this.I0 = i2;
        this.J0 = false;
        return this;
    }

    public ux0 D2(String str) {
        this.F0 = str;
        return this;
    }

    public ux0 E2(String str, View.OnClickListener onClickListener) {
        this.K0 = str;
        this.L0 = onClickListener;
        return this;
    }

    protected void F2() {
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        TextView textView = (TextView) s0.findViewById(c12.w2);
        TextView textView2 = (TextView) s0.findViewById(c12.I0);
        View findViewById = s0.findViewById(c12.f3);
        ImageView imageView = (ImageView) s0.findViewById(c12.B3);
        TextView textView3 = (TextView) s0.findViewById(c12.K);
        TextView textView4 = (TextView) s0.findViewById(c12.B);
        TextView textView5 = (TextView) s0.findViewById(c12.y);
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
            findViewById.setVisibility(this.J0 ? 0 : 8);
        }
        if (imageView != null) {
            if (this.H0 != 0) {
                imageView.setImageDrawable(new v10(s0.getContext()).b(this.H0, this.I0));
            }
            imageView.setVisibility((this.J0 && this.H0 == 0) ? 8 : 0);
        }
        if (textView3 != null) {
            String str3 = this.K0;
            if (str3 == null || str3.isEmpty()) {
                textView3.setVisibility(8);
            } else {
                textView3.setText(this.K0);
                textView3.setOnClickListener(this.L0);
                textView3.setVisibility(0);
            }
        }
        if (textView4 != null) {
            String str4 = this.M0;
            if (str4 == null || str4.isEmpty()) {
                textView4.setVisibility(8);
            } else {
                textView4.setText(this.M0);
                textView4.setOnClickListener(this.N0);
                textView4.setVisibility(0);
            }
        }
        if (textView5 != null) {
            if (TextUtils.isEmpty(this.O0)) {
                textView5.setVisibility(8);
            } else {
                textView5.setText(this.O0);
                textView5.setOnClickListener(this.P0);
                textView5.setVisibility(0);
            }
        }
        View[] viewArr = {null, s0.findViewById(c12.L0), s0.findViewById(c12.M0)};
        View[] viewArr2 = {textView3, textView5, textView4};
        int i = 0;
        while (true) {
            if (i >= 3) {
                i = 0;
                break;
            }
            View view = viewArr2[i];
            if (view != null && view.getVisibility() == 0) {
                break;
            } else {
                i++;
            }
        }
        for (int i2 = i + 1; i2 < 3; i2++) {
            if (viewArr[i2] != null) {
                View view2 = viewArr2[i2];
                if (view2 == null || view2.getVisibility() != 0) {
                    viewArr[i2].setVisibility(8);
                } else {
                    viewArr[i2].setVisibility(0);
                }
            }
        }
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void O0(Bundle bundle) {
        super.O0(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(p12.A, viewGroup);
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        F2();
    }
}
