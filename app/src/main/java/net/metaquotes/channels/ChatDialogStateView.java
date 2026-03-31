package net.metaquotes.channels;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import defpackage.ea2;
import defpackage.nl1;
import defpackage.t92;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ChatDialogStateView extends View {
    private static RectF s = new RectF();
    private static Paint t;
    private int m;
    private int n;
    private boolean o;
    private boolean p;
    private Drawable q;
    private Drawable r;

    static {
        Paint paint = new Paint();
        t = paint;
        paint.setAntiAlias(true);
    }

    public ChatDialogStateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.n = 0;
        this.o = false;
        this.p = false;
        setupUi(context);
    }

    private void setupUi(Context context) {
        this.m = context.getResources().getColor(t92.c);
        Drawable drawable = context.getDrawable(ea2.m);
        this.q = drawable;
        if (drawable != null) {
            this.q = drawable.mutate();
        }
        Drawable drawable2 = context.getDrawable(ea2.l);
        this.r = drawable2;
        if (drawable2 != null) {
            this.r = drawable2.mutate();
        }
    }

    public void a(Canvas canvas, Drawable drawable, int i, int i2) {
        if (drawable == null || canvas == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        int i3 = (i2 - intrinsicHeight) / 2;
        drawable.setBounds(0, i3, intrinsicWidth, intrinsicHeight + i3);
        drawable.setTint(this.m);
        drawable.draw(canvas);
    }

    public void b(int i, boolean z) {
        this.n = i;
        this.o = false;
        this.p = false;
        setVisibility((!z || i <= 0) ? 8 : 0);
        invalidate();
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0011, code lost:
    
        if (r5.totalUsers > 1) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(net.metaquotes.channels.ChatDialog r5, long r6, boolean r8) {
        /*
            r4 = this;
            if (r5 != 0) goto L3
            return
        L3:
            int r0 = r5.unreadCount
            r4.n = r0
            long r0 = r5.titleUser
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            r1 = 0
            if (r0 != 0) goto L14
            int r0 = r5.totalUsers
            r2 = 1
            if (r0 <= r2) goto L14
            goto L15
        L14:
            r2 = r1
        L15:
            r4.o = r2
            boolean r0 = r5.isUnseen()
            r4.p = r0
            if (r8 == 0) goto L2a
            int r8 = r4.n
            if (r8 > 0) goto L2c
            long r2 = r5.titleUser
            int r5 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r5 != 0) goto L2a
            goto L2c
        L2a:
            r1 = 8
        L2c:
            r4.setVisibility(r1)
            r4.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.channels.ChatDialogStateView.c(net.metaquotes.channels.ChatDialog, long, boolean):void");
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.n <= 0) {
            if (this.o) {
                if (this.p) {
                    a(canvas, this.q, getWidth(), getHeight());
                    return;
                } else {
                    a(canvas, this.r, getWidth(), getHeight());
                    return;
                }
            }
            return;
        }
        t.setColor(this.m);
        int b = (int) nl1.b(8.0f);
        int min = Math.min(getWidth(), getHeight());
        if (min <= b) {
            b = min;
        }
        s.set((getWidth() - b) / 2, (getHeight() - b) / 2, r1 + b, r2 + b);
        canvas.drawOval(s, t);
    }

    public ChatDialogStateView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.n = 0;
        this.o = false;
        this.p = false;
        setupUi(context);
    }
}
