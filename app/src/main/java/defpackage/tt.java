package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import com.google.android.material.bottomsheet.a;
import net.metaquotes.channels.ChatMessage;
import net.metaquotes.channels.CropView;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class tt extends aw0 {
    private CropView M0;
    private Bitmap N0;
    private sx0 O0;

    public static /* synthetic */ void a3(DialogInterface dialogInterface) {
        if (dialogInterface instanceof a) {
            ((a) dialogInterface).r().L0(false);
        }
    }

    private void b3() {
        CropView cropView = (CropView) G2(c12.Y0);
        this.M0 = cropView;
        cropView.setSource(this.N0);
        G2(c12.B).setOnClickListener(new View.OnClickListener() { // from class: qt
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                tt.this.c3(view);
            }
        });
        G2(c12.I).setOnClickListener(new View.OnClickListener() { // from class: rt
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                tt.this.d3(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c3(View view) {
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d3(View view) {
        e3();
    }

    private void e3() {
        Bitmap result = this.M0.getResult();
        if (result != null) {
            try {
                result = Bitmap.createScaledBitmap(result, ChatMessage.OVERRIDE, ChatMessage.OVERRIDE, true);
            } catch (OutOfMemoryError e) {
                e.printStackTrace();
                System.gc();
                result = Bitmap.createScaledBitmap(result, ChatMessage.OVERRIDE, ChatMessage.OVERRIDE, true);
            }
        }
        sx0 sx0Var = this.O0;
        if (sx0Var != null) {
            sx0Var.a(result);
        }
        n2();
    }

    @Override // defpackage.cg
    protected int I2() {
        return p12.f;
    }

    @Override // defpackage.cg
    public String J2() {
        return tt.class.getSimpleName();
    }

    @Override // defpackage.cg
    protected void M2() {
        b3();
    }

    public tt f3(Bitmap bitmap) {
        this.N0 = bitmap;
        return this;
    }

    public tt g3(sx0 sx0Var) {
        this.O0 = sx0Var;
        return this;
    }

    @Override // defpackage.cg, com.google.android.material.bottomsheet.b, defpackage.z6, androidx.fragment.app.f
    public Dialog s2(Bundle bundle) {
        Dialog s2 = super.s2(bundle);
        s2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: st
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                tt.a3(dialogInterface);
            }
        });
        return s2;
    }
}
