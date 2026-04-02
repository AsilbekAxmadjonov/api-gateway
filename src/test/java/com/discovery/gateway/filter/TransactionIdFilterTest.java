package com.discovery.gateway.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.slf4j.MDC;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TransactionIdFilterTest {

    private TransactionIdFilter filter;
    private HttpServletRequest request;
    private HttpServletResponse response;
    private FilterChain filterChain;

    @BeforeEach
    void setUp() {
        filter = new TransactionIdFilter();
        request = mock(HttpServletRequest.class);
        response = mock(HttpServletResponse.class);
        filterChain = mock(FilterChain.class);
    }

    @Test
    void shouldGenerateTransactionIdIfHeaderMissing() throws ServletException, IOException {
        when(request.getHeader(TransactionIdFilter.HEADER)).thenReturn(null);

        ArgumentCaptor<String> headerCaptor = ArgumentCaptor.forClass(String.class);

        filter.doFilterInternal(request, response, filterChain);

        verify(response).setHeader(eq(TransactionIdFilter.HEADER), headerCaptor.capture());
        String generatedTxId = headerCaptor.getValue();
        assertNotNull(generatedTxId);
        assertFalse(generatedTxId.isBlank());

        verify(request).setAttribute(TransactionIdFilter.HEADER, generatedTxId);

        assertNull(MDC.get("txId"));

        verify(filterChain).doFilter(request, response);
    }

    @Test
    void shouldUseExistingTransactionIdHeader() throws ServletException, IOException {
        String existingTxId = "existing-12345";
        when(request.getHeader(TransactionIdFilter.HEADER)).thenReturn(existingTxId);

        filter.doFilterInternal(request, response, filterChain);

        verify(response).setHeader(TransactionIdFilter.HEADER, existingTxId);
        verify(request).setAttribute(TransactionIdFilter.HEADER, existingTxId);
        assertNull(MDC.get("txId"));
        verify(filterChain).doFilter(request, response);
    }
}
