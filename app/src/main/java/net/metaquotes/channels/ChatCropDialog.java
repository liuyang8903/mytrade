package net.metaquotes.channels;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.a90;
import defpackage.c12;
import defpackage.p12;
import defpackage.rv0;
import defpackage.ui1;
import defpackage.yp1;
import net.metaquotes.channels.ChatCropDialog;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ChatCropDialog extends l1 {
    private CropView L0;
    private a90 M0;

    private int S2(Bundle bundle) {
        if (bundle != null) {
            return bundle.getInt("NAV_BACK_STACK");
        }
        return -1;
    }

    private Class T2(Bundle bundle) {
        if (bundle != null) {
            return (Class) bundle.getSerializable("VIEW_MODEL_CLASS");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U2(Bitmap bitmap) {
        CropView cropView = this.L0;
        if (cropView != null) {
            cropView.setSource(bitmap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V2(View view) {
        Y2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W2(View view) {
        Z2();
    }

    private void X2() {
        NavHostFragment.o2(this).P();
    }

    private void Y2() {
        this.M0.o(null);
        X2();
    }

    private void Z2() {
        Bitmap result = this.L0.getResult();
        this.L0.setSource(null);
        if (result != null) {
            try {
                result = Bitmap.createScaledBitmap(result, ChatMessage.OVERRIDE, ChatMessage.OVERRIDE, true);
            } catch (OutOfMemoryError unused) {
                System.gc();
                result = Bitmap.createScaledBitmap(result, ChatMessage.OVERRIDE, ChatMessage.OVERRIDE, true);
            }
        }
        this.M0.o(result);
        X2();
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(p12.q, viewGroup, false);
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        H2("Crop an image");
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        ui1 s = NavHostFragment.o2(this).s(S2(L()));
        try {
            this.M0 = (a90) new androidx.lifecycle.f0(s, rv0.a(R1(), s)).b(T2(L()));
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.L0 = (CropView) view.findViewById(c12.Y0);
        this.M0.m().j(t0(), new yp1() { // from class: ro
            @Override // defpackage.yp1
            public final void d(Object obj) {
                ChatCropDialog.this.U2((Bitmap) obj);
            }
        });
        View findViewById = view.findViewById(c12.v);
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: so
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ChatCropDialog.this.V2(view2);
                }
            });
        }
        View findViewById2 = view.findViewById(c12.w);
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(new View.OnClickListener() { // from class: to
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ChatCropDialog.this.W2(view2);
                }
            });
        }
    }
}
