import React, { useEffect, useState } from "react";

export type VerifyMethod = "email" | "phone";

interface VerifyAccountModalProps {
  isOpen: boolean;
  email: string;
  phone: string;
  onClose: () => void;
  onSendCode?: (method: VerifyMethod) => Promise<void> | void;
  onVerified: (method: VerifyMethod, code: string) => Promise<void> | void;
}

export const VerifyAccountModal: React.FC<VerifyAccountModalProps> = ({
  isOpen,
  email,
  phone,
  onClose,
  onSendCode,
  onVerified
}) => {
  const [method, setMethod] = useState<VerifyMethod>("email");
  const [step, setStep] = useState<"choose" | "otp">("choose");
  const [otpCode, setOtpCode] = useState("");
  const [countdown, setCountdown] = useState(0);
  const [loading, setLoading] = useState(false);
  const [errorMsg, setErrorMsg] = useState("");

  useEffect(() => {
    if (!isOpen) {
      setMethod("email");
      setStep("choose");
      setOtpCode("");
      setCountdown(0);
      setLoading(false);
      setErrorMsg("");
      return;
    }
    const onKeyDown = (e: KeyboardEvent) => {
      if (e.key === "Escape" && !loading) onClose();
    };
    window.addEventListener("keydown", onKeyDown);
    return () => window.removeEventListener("keydown", onKeyDown);
  }, [isOpen, loading, onClose]);

  useEffect(() => {
    if (countdown <= 0) return;
    const timer = window.setInterval(() => {
      setCountdown((prev) => (prev <= 1 ? 0 : prev - 1));
    }, 1000);
    return () => window.clearInterval(timer);
  }, [countdown]);

  if (!isOpen) return null;

  const destination = method === "email" ? email : phone;

  const handleSendVerificationCode = async () => {
    setErrorMsg("");
    setLoading(true);
    try {
      await onSendCode?.(method);
      setStep("otp");
      setOtpCode("");
      setCountdown(60);
    } catch (err) {
      setErrorMsg(
        err instanceof Error && err.message
          ? err.message
          : "Không thể gửi mã xác thực. Vui lòng thử lại."
      );
    } finally {
      setLoading(false);
    }
  };

  const handleVerifySubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    setErrorMsg("");

    const cleanedCode = otpCode.trim();
    if (!/^\d{6}$/.test(cleanedCode)) {
      setErrorMsg("Vui lòng nhập đầy đủ mã xác thực gồm 6 chữ số.");
      return;
    }

    setLoading(true);
    try {
      await onVerified(method, cleanedCode);
    } catch (err) {
      setErrorMsg(
        err instanceof Error && err.message
          ? err.message
          : "Mã xác thực không hợp lệ hoặc đã hết hạn."
      );
    } finally {
      setLoading(false);
    }
  };

  return (
    <div
      className="modal fade show d-block"
      tabIndex={-1}
      role="dialog"
      aria-modal="true"
      aria-labelledby="verifyAccountModalTitle"
      style={{ backgroundColor: "rgba(19, 27, 46, 0.56)", zIndex: 1065 }}
      onClick={(e) => {
        if (e.target === e.currentTarget && !loading) onClose();
      }}
    >
      <div className="modal-dialog modal-dialog-centered">
        <div className="modal-content border-0 rounded-4 shadow-lg overflow-hidden">
          <div className="modal-header border-bottom border-surface px-4 pt-4 pb-3">
            <div className="d-flex align-items-center gap-2">
              <div
                className="nx-box-10 rounded-3 d-flex align-items-center justify-content-center bg-primary-soft text-primary flex-shrink-0"
              >
                <span className="material-symbols-outlined nx-icon-22">verified_user</span>
              </div>
              <div>
                <h5
                  className="modal-title nx-title-lg fw-bold text-on-surface mb-0"
                  id="verifyAccountModalTitle"
                >
                  Xác thực tài khoản
                </h5>
                <p className="nx-fs-xs text-outline mb-0">
                  {step === "choose"
                    ? "Chọn phương thức nhận mã xác thực (OTP)"
                    : "Nhập mã xác thực gồm 6 chữ số"}
                </p>
              </div>
            </div>
            <button
              type="button"
              className="btn-close"
              aria-label="Đóng"
              disabled={loading}
              onClick={onClose}
            />
          </div>

          <div className="modal-body px-4 py-4">
            {errorMsg && (
              <div
                className="alert alert-danger d-flex align-items-center gap-2 rounded-3 py-2 px-3 small mb-3"
                role="alert"
              >
                <span className="material-symbols-outlined nx-icon-18 flex-shrink-0">error</span>
                <span>{errorMsg}</span>
              </div>
            )}

            {step === "choose" ? (
              <div>
                <p className="small text-on-surface-variant mb-3">
                  Tài khoản của bạn đã được tạo. Vui lòng chọn một trong hai phương thức dưới đây để
                  nhận mã OTP kích hoạt tài khoản:
                </p>

                <div className="d-flex flex-column gap-2 mb-4" role="radiogroup" aria-label="Phương thức xác thực">
                  <button
                    type="button"
                    role="radio"
                    aria-checked={method === "email"}
                    className={`w-100 text-start p-3 rounded-3 border d-flex align-items-center justify-content-between gap-3 nx-transition ${
                      method === "email"
                        ? "border-primary bg-primary-soft"
                        : "border-surface bg-surface-low"
                    }`}
                    onClick={() => setMethod("email")}
                  >
                    <div className="d-flex align-items-center gap-3 nx-min-w-0">
                      <div
                        className={`nx-box-10 rounded-3 d-flex align-items-center justify-content-center flex-shrink-0 ${
                          method === "email"
                            ? "bg-primary text-white"
                            : "bg-surface-lowest text-on-surface-variant border border-surface"
                        }`}
                      >
                        <span className="material-symbols-outlined nx-icon-20">mail</span>
                      </div>
                      <div className="nx-min-w-0">
                        <div className="fw-semibold small text-on-surface">Xác thực qua Email</div>
                        <div className="nx-fs-xs text-outline text-truncate">
                          {email || "Chưa có địa chỉ Email"}
                        </div>
                      </div>
                    </div>
                    <span
                      className={`material-symbols-outlined nx-icon-20 flex-shrink-0 ${
                        method === "email" ? "text-primary" : "text-outline"
                      }`}
                    >
                      {method === "email" ? "radio_button_checked" : "radio_button_unchecked"}
                    </span>
                  </button>

                  <button
                    type="button"
                    role="radio"
                    aria-checked={method === "phone"}
                    className={`w-100 text-start p-3 rounded-3 border d-flex align-items-center justify-content-between gap-3 nx-transition ${
                      method === "phone"
                        ? "border-primary bg-primary-soft"
                        : "border-surface bg-surface-low"
                    }`}
                    onClick={() => setMethod("phone")}
                  >
                    <div className="d-flex align-items-center gap-3 nx-min-w-0">
                      <div
                        className={`nx-box-10 rounded-3 d-flex align-items-center justify-content-center flex-shrink-0 ${
                          method === "phone"
                            ? "bg-primary text-white"
                            : "bg-surface-lowest text-on-surface-variant border border-surface"
                        }`}
                      >
                        <span className="material-symbols-outlined nx-icon-20">sms</span>
                      </div>
                      <div className="nx-min-w-0">
                        <div className="fw-semibold small text-on-surface">
                          Xác thực qua Số điện thoại
                        </div>
                        <div className="nx-fs-xs text-outline text-truncate">
                          {phone || "Chưa có Số điện thoại"}
                        </div>
                      </div>
                    </div>
                    <span
                      className={`material-symbols-outlined nx-icon-20 flex-shrink-0 ${
                        method === "phone" ? "text-primary" : "text-outline"
                      }`}
                    >
                      {method === "phone" ? "radio_button_checked" : "radio_button_unchecked"}
                    </span>
                  </button>
                </div>

                <div className="d-flex flex-column gap-2">
                  <button
                    type="button"
                    className="btn btn-primary w-100 rounded-3 fw-semibold d-flex align-items-center justify-content-center gap-2"
                    style={{ minHeight: "44px" }}
                    disabled={loading || !destination}
                    onClick={handleSendVerificationCode}
                  >
                    {loading ? (
                      <>
                        <span
                          className="spinner-border spinner-border-sm"
                          role="status"
                          aria-hidden="true"
                        />
                        <span>Đang gửi mã...</span>
                      </>
                    ) : (
                      <>
                        <span>
                          Gửi mã qua {method === "email" ? "Email" : "Số điện thoại"}
                        </span>
                        <span className="material-symbols-outlined nx-icon-18">arrow_forward</span>
                      </>
                    )}
                  </button>

                  <button
                    type="button"
                    className="btn btn-link text-decoration-none text-outline small fw-medium"
                    disabled={loading}
                    onClick={onClose}
                  >
                    Để sau
                  </button>
                </div>
              </div>
            ) : (
              <form onSubmit={handleVerifySubmit} noValidate>
                <div className="p-3 rounded-3 bg-surface-low border border-surface mb-3 d-flex align-items-center justify-content-between gap-2">
                  <div className="small text-on-surface-variant nx-min-w-0">
                    Mã OTP đã gửi đến{" "}
                    <strong className="text-on-surface text-break">{destination}</strong>
                  </div>
                  <button
                    type="button"
                    className="nx-fs-xs text-primary fw-semibold flex-shrink-0 nx-hover-underline"
                    disabled={loading}
                    onClick={() => {
                      setStep("choose");
                      setErrorMsg("");
                    }}
                  >
                    Đổi phương thức
                  </button>
                </div>

                <div className="mb-3">
                  <label
                    className="form-label nx-label-md fw-medium text-on-surface mb-1"
                    htmlFor="verifyOtpInput"
                  >
                    Mã xác thực (6 chữ số)
                  </label>
                  <input
                    id="verifyOtpInput"
                    type="text"
                    inputMode="numeric"
                    autoComplete="one-time-code"
                    maxLength={6}
                    className="form-control text-center fw-bold fs-4 text-primary rounded-3"
                    style={{ minHeight: "52px", letterSpacing: "0.35em" }}
                    placeholder="••••••"
                    value={otpCode}
                    onChange={(e) => setOtpCode(e.target.value.replace(/\D/g, "").slice(0, 6))}
                  />
                </div>

                <div className="d-flex align-items-center justify-content-between mb-4">
                  <span className="nx-fs-xs text-outline">Không nhận được mã?</span>
                  <button
                    type="button"
                    className="nx-fs-xs fw-semibold text-primary nx-hover-underline"
                    disabled={countdown > 0 || loading}
                    onClick={handleSendVerificationCode}
                  >
                    {countdown > 0 ? `Gửi lại sau (${countdown}s)` : "Gửi lại mã"}
                  </button>
                </div>

                <button
                  type="submit"
                  className="btn btn-primary w-100 rounded-3 fw-semibold d-flex align-items-center justify-content-center gap-2"
                  style={{ minHeight: "44px" }}
                  disabled={loading}
                >
                  {loading ? (
                    <>
                      <span
                        className="spinner-border spinner-border-sm"
                        role="status"
                        aria-hidden="true"
                      />
                      <span>Đang xác thực...</span>
                    </>
                  ) : (
                    <>
                      <span className="material-symbols-outlined nx-icon-18">check_circle</span>
                      <span>Xác nhận tài khoản</span>
                    </>
                  )}
                </button>
              </form>
            )}
          </div>
        </div>
      </div>
    </div>
  );
};

export default VerifyAccountModal;
