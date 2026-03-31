package net.metaquotes.channels;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import defpackage.ma2;
import defpackage.za2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ChatDownloadButtonNew extends FrameLayout {
    private FrameLayout m;
    private CircularProgressIndicator n;
    private ImageView o;
    private ImageView p;

    public ChatDownloadButtonNew(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context);
    }

    private void b(Context context) {
        View.inflate(context, za2.h0, this);
        this.m = (FrameLayout) findViewById(ma2.J0);
        this.n = (CircularProgressIndicator) findViewById(ma2.a3);
        this.o = (ImageView) findViewById(ma2.J3);
        this.p = (ImageView) findViewById(ma2.K3);
        a();
    }

    public void a() {
        this.m.setVisibility(8);
    }

    public void setState(a aVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.n.setProgress(aVar.b, true);
        } else {
            this.n.setProgress(aVar.b);
        }
        int ordinal = aVar.a.ordinal();
        if (ordinal == 0) {
            this.m.setVisibility(0);
            this.o.setVisibility(0);
            this.n.setVisibility(8);
            this.p.setVisibility(8);
            return;
        }
        if (ordinal != 1) {
            if (ordinal != 2) {
                return;
            }
            this.m.setVisibility(8);
        } else {
            this.m.setVisibility(0);
            this.n.setVisibility(0);
            this.p.setVisibility(0);
            this.o.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class a {
        private EnumC0115a a;
        private int b;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: net.metaquotes.channels.ChatDownloadButtonNew$a$a, reason: collision with other inner class name */
        public enum EnumC0115a {
            NOT_DOWNLOADED,
            PROGRESS,
            DOWNLOADED
        }

        public a(EnumC0115a enumC0115a) {
            this.a = enumC0115a;
            this.b = 0;
        }

        public static a c() {
            return new a(EnumC0115a.DOWNLOADED);
        }

        public static a d() {
            return new a(EnumC0115a.NOT_DOWNLOADED);
        }

        public static a e(int i) {
            return new a(EnumC0115a.PROGRESS, i);
        }

        public String toString() {
            return "DownloadState{state=" + this.a + ", progress=" + this.b + '}';
        }

        public a(EnumC0115a enumC0115a, int i) {
            this.a = enumC0115a;
            this.b = i;
        }
    }

    public ChatDownloadButtonNew(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        b(context);
    }
}
